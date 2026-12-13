package irvine.oeis.a190;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.QuotientWalks;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A190071 T(n,k)=Number of arrangements of n+1 nonzero numbers x(i) in -k..k with the sum of div(x(i),x(i+1)), where div(a,b)=a/b produces the integer quotient implying a nonnegative remainder, equal to zero.
 * @author Gregory Morse
 */
public class A190071 extends UpperLeftTriangle {

  private final Map<Integer, QuotientWalks> mColumns = new HashMap<>();

  /** Construct the sequence. */
  public A190071() {
    super(1, 1, -1);
  }

  @Override
  public Z matrixElement(final int steps, final int bound) {
    return mColumns.computeIfAbsent(bound, QuotientWalks::new).count(steps);
  }
}
