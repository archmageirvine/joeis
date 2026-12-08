package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A135080 Triangle, read by rows, that transforms diagonals in the table of coefficients in the successive iterations of x+x^2 (cf. A122888).
 * iterations of x+x^2 (cf. A122888).
 * @author Gregory Morse
 */
public class A135080 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A135080() {
    super(0, Mode.DIAGONAL_SHIFT, k -> k == 1 ? Z.ONE : Z.ZERO);
  }
}
