package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A244394 Consider a number n with m decimal digits, m&gt;1. The sequence lists the numbers n such that the prefix of length m-1 and the suffix of length m-1 both have the same sum of divisors.
 * @author Gregory Morse
 */
public class A244394 extends FilterSequence {

  private static boolean accept(final Z n) {
    final Z suffix = new Z(n.toString().substring(1));
    return !suffix.isZero() && Functions.SIGMA1.z(n.divide(10)).equals(Functions.SIGMA1.z(suffix));
  }

  /** Construct the sequence. */
  public A244394() {
    super(1, new A000027().skip(9), A244394::accept);
  }
}
