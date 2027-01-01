package irvine.oeis.a275;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A275616 Numbers k such that k and omega(k) are relatively prime, where omega(n) (A001221) is the number of distinct prime divisors of n.
 * @author Gregory Morse
 */
public class A275616 extends FilterSequence {

  /** Construct the sequence. */
  public A275616() {
    super(1, new A000027(), n -> n.gcd(Functions.OMEGA.z(n)).equals(Z.ONE));
  }
}
