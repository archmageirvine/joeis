package irvine.oeis.a181;

import irvine.math.z.RookWalkCounts;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A181731 Table A(d,n) of the number of paths of a chess rook in a d-dimensional hypercube from (0...0) to (n...n) where the rook may move in steps that are multiples of (1,0..0), (0,1,0..0), ..., (0..0,1).
 * @author Gregory Morse
 */
public class A181731 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A181731() {
    super(1, 0, 1, -1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return RookWalkCounts.count(n, k, false);
  }
}
