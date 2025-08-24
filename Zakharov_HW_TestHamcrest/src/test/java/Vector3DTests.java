import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

import static org.hamcrest.MatcherAssert.assertThat;

public class Vector3DTests {


    @Test
    public void testAdd() {

        // Arrange:
        Vector3D vector1 = new Vector3D(1.0, 2.0, 3.0);
        Vector3D vector2 = new Vector3D(4.0, 5.0, 6.0);
        double[] expected = new double[]{5.0, 7.0, 9.0};

        // Act
        double[] result = vector1.add(vector2).getVector();

        // Assert
        assertThat(result, is(expected));
    }

    @Test
    public void testSubtract() {

        // Arrange:
        Vector3D vector1 = new Vector3D(5.0, 6.0, 7.0);
        Vector3D vector2 = new Vector3D(4.0, 5.0, 6.0);
        double[] expected = new double[]{1.0, 1.0, 1.0};

        // Act
        double[] result = vector1.subtract(vector2).getVector();

        // Assert
        assertThat(result, is(expected));

    }

    @Test
    public void testMultiply() {

        // Arrange:
        Vector3D vector1 = new Vector3D(5.0, 6.0, 7.0);
        double alpha = 2.0;
        double[] expected = new double[]{10.0, 12.0, 14.0};

        // Act
        double[] result = vector1.multiply(alpha).getVector();

        // Assert
        assertThat(result, is(expected));
    }

    @Test
    public void testModule() {

        // Arrange:
        Vector3D vector1 = new Vector3D(1.0, 2.0, 3.0);
        double expected = 3.741657386;


        // Act
        double result = vector1.module();

        // Assert
        assertThat(result, is(closeTo(expected, 0.000000001)));
    }

    @Test
    public void testScalarMultiply() {

        // Arrange:
        Vector3D vector1 = new Vector3D(1.0, 2.0, 3.0);
        Vector3D vector2 = new Vector3D(2.0, 3.0, 4.0);
        double expected = 20.0;

        // Act
        double result = vector1.scalarMultiply(vector2);

        // Assert
        assertThat(result, is(expected));
    }
}
