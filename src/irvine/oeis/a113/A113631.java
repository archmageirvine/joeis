package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.a002.A002375;

/**
 * A113631 Number of distinct representations of (2n)^2 as the sum of two primes.
 * @author Gregory Morse
 */
public class A113631 extends A002375 {

  /** Construct the sequence. */
  public A113631() {
    setOffset(0);
    mN = -1;
  }

  @Override
  public Z a(final long n) {
    // Apart from 2+2 at n=1, every representation uses two odd primes.
    return n <= 1 ? Z.valueOf(n) : super.a(2 * n * n);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
