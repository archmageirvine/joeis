package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A267999 Numbers k &gt; 1 such that gcd(k, 2^k - 2) = 1.
 * @author Gregory Morse
 */
public class A267999 extends FilterSequence {

  /** Construct the sequence. */
  public A267999() {
    super(1, new A000027(), n -> n.compareTo(Z.ONE) > 0 && Z.TWO.modPow(n, n).subtract(2).gcd(n).isOne());
  }
}
