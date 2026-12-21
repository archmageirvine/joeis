package irvine.oeis.a371;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371447 Numbers whose binary indices of prime indices cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A371447 extends PrimeIndexPredicateSequence {

  static boolean covers(final int[] p) {
    int mask = 0;
    for (final int v : p) {
      mask |= v;
    }
    return (mask & (mask + 1)) == 0;
  }

  /** Construct the sequence. */
  public A371447() {
    super(true, p -> covers(p));
  }
}
