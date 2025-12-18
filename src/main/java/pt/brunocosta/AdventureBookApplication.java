package pt.brunocosta;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import pt.brunocosta.services.BookLoaderService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@SpringBootApplication
public class AdventureBookApplication implements ApplicationRunner {

  private final BookLoaderService bookLoaderService;

  public AdventureBookApplication( BookLoaderService bookLoaderService ) {
    this.bookLoaderService = bookLoaderService;
  }

  @Override
  public void run( ApplicationArguments args ) throws Exception {
    //get books from resources and load them
    ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver( this.getClass().getClassLoader() );
    Resource[] resources = resolver.getResources( "classpath:/books/*.json");
    for (Resource resource : resources) {
      // Load each book as string
      try {
        String bookContentAsString = resource.getContentAsString( StandardCharsets.UTF_8 );
        bookLoaderService.loadBook( bookContentAsString );
      } catch ( IOException e ) {
        System.err.println( "Failed to load book from resource: " + resource.getFilename() );
      } catch ( Exception e ) {
        System.err.println( "Error processing book from resource: " + resource.getFilename() + " - " + e.getMessage() );
      }
    }
  }


  public static void main(String[] args) {
    SpringApplication.run(AdventureBookApplication.class, args);
  }

}
