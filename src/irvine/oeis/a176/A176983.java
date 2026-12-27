package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A176983 Primes p such that smallest prime q &gt; p^2 is of form q = p^2 + k^2.
 * @author Gregory Morse
 */
public class A176983 extends FilterSequence {

  /** Construct the sequence. */
  public A176983() {
    super(1, new A000040(), n -> Functions.NEXT_PRIME.z(n.square()).subtract(n.square()).isSquare());
  }
}
