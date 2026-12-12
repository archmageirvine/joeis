package irvine.oeis.a331;

import irvine.oeis.DivisorCompositions;

/**
 * A331928 Number of compositions (ordered partitions) of n into distinct proper divisors of n.
 * @author Gregory Morse
 */
public class A331928 extends DivisorCompositions {

  /** Construct the sequence. */
  public A331928() {
    super((n, d) -> d < n, true);
  }
}
