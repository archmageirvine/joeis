package irvine.oeis.a294;

import irvine.oeis.DivisorCompositions;

/**
 * A294137 Number of compositions (ordered partitions) of n into nontrivial divisors of n.
 * @author Gregory Morse
 */
public class A294137 extends DivisorCompositions {

  /** Construct the sequence. */
  public A294137() {
    super((n, d) -> d > 1 && d < n, false);
  }
}
