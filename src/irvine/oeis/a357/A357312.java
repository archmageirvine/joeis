package irvine.oeis.a357;

import irvine.oeis.DivisorCompositions;

/**
 * A357312 Number of compositions (ordered partitions) of n into divisors of n that are smaller than sqrt(n).
 * @author Gregory Morse
 */
public class A357312 extends DivisorCompositions {

  /** Construct the sequence. */
  public A357312() {
    super((n, d) -> d < n / d, false);
  }
}
