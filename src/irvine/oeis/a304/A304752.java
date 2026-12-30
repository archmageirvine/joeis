package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.a113.A113552;

/**
 * A304752 Beginning with a(1) = 1, for n &gt; 1, a(n) = the least divisor of a(n-1) not included earlier, otherwise a(n) = the least multiple m*a(n-1) such that m is not a divisor of a(n-1) and m*a(n-1) is not included earlier.
 * @author Gregory Morse
 */
public class A304752 extends A113552 {

  @Override
  protected boolean accept(final Z n, final long m) {
    return n.mod(m) != 0;
  }
}
