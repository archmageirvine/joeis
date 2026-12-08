package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A166890 Triangle, read by rows, that transforms diagonals in the table of coefficients of successive iterations of x*(1+x)^2 (cf. A166888).
 * of x*(1+x)^2 (cf. A166888).
 * @author Gregory Morse
 */
public class A166890 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A166890() {
    super(1, Mode.DIAGONAL_SHIFT, k -> k == 1 ? Z.TWO : k == 2 ? Z.ONE : Z.ZERO);
  }
}
