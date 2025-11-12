package in.sp.main.entity;

import org.springframework.data.mongodb.core.mapping.Document;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Document(collection = "student")
public class Student 
{
  private int id;
  private String name;
  private String city;
  private String college;
}
