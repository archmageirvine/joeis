package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A166884 Triangle, read by rows, that transforms diagonals in the table of coefficients of successive iterations of x+x^2+x^3 (cf. A166880).
 * of x+x^2+x^3 (cf. A166880).
 * @author Gregory Morse
 */
public class A166884 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A166884() {
    super(0, Mode.DIAGONAL_SHIFT, k -> k <= 2 ? Z.ONE : Z.ZERO);
  }
}
