package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.triangle.IterationTransformTriangle;

/**
 * A233530 Triangle, read by rows, that transforms diagonals in the table of coefficients in the successive iterations of the g.f. (A233531) such that column 0 consists of all zeros after row 1.
 * iterations of the g.f. (A233531) such that column 0 consists of all zeros after row 1.
 * @author Gregory Morse
 */
public class A233530 extends IterationTransformTriangle {

  /** Construct the sequence. */
  public A233530() {
    super(0, k -> k <= 1 ? Z.ONE : Z.ZERO);
  }
}
