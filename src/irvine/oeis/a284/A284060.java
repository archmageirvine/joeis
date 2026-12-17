package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a020.A020994;

/**
 * A284060 Primes that are left-, left/right-, and right-truncatable.
 * @author Georg Fischer, Gregory Morse
 */
public class A284060 extends FiniteSequence {

  private static boolean isTruncatable(final String s) {
    if (s.length() <= 2) {
      return true;
    }
    final String inner = s.substring(1, s.length() - 1);
    return new Z(inner).isProbablePrime() && isTruncatable(inner);
  }

  /** Construct the sequence. */
  public A284060() {
    super(1, FINITE, new Z[0]);
    final A020994 seq = new A020994();
    for (Z k; (k = seq.next()) != null; ) {
      if (isTruncatable(k.toString())) {
        add(k);
      }
    }
  }
}
