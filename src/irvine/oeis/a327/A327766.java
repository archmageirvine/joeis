package irvine.oeis.a327;

import irvine.oeis.DivisorCompositions;

/**
 * A327766 Number of compositions (ordered partitions) of n into divisors of n that are at most sqrt(n).
 * @author Gregory Morse
 */
public class A327766 extends DivisorCompositions {

  /** Construct the sequence. */
  public A327766() {
    super((n, d) -> d <= n / d, false);
  }
}
