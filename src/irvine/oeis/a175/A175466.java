package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.base.BinarySubstrings;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A175466 Table read by antidiagonals: a(m,n) = the largest positive integer occurring, when written in binary, as a substring in both binary m and binary n.
 * @author Gregory Morse
 */
public class A175466 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A175466() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return Z.valueOf(BinarySubstrings.largestCommon(Integer.toBinaryString(m), Integer.toBinaryString(n)));
  }
}
