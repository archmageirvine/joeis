package irvine.oeis.a331;

import irvine.oeis.DivisorCompositions;

/**
 * A331927 Number of compositions (ordered partitions) of n into distinct divisors of n.
 * @author Gregory Morse
 */
public class A331927 extends DivisorCompositions {

  /** Construct the sequence. */
  public A331927() {
    super((n, d) -> true, true);
  }
}
