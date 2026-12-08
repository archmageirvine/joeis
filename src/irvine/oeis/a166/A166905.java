package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A166905 Triangle, read by rows, that transforms rows into diagonals in the table A158825 of coefficients in successive iterations of x*Catalan(x) (cf. A000108).
 * successive iterations of x*Catalan(x) (cf. A000108).
 * @author Gregory Morse
 */
public class A166905 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A166905() {
    super(0, Mode.ROW_TO_DIAGONAL, k -> Functions.CATALAN.z(k));
  }
}
