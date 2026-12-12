package irvine.oeis.a119;

import irvine.math.lattice.GridPointLines;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A119439 Triangle T(n,k) = number of sets of m points determined by the intersection of a line with an n X n grid of points.
 * @author Gregory Morse
 */
public class A119439 extends LambdaTriangle {

  /** Construct the sequence. */
  public A119439() {
    super(0, (n, k) -> k == 0 ? Z.ONE : k == 1 ? Z.valueOf((long) n * n) : GridPointLines.lines(n, n, k));
  }
}
