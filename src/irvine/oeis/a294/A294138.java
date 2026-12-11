package irvine.oeis.a294;

import irvine.oeis.DivisorCompositions;

/**
 * A294138 Number of compositions (ordered partitions) of n into proper divisors of n.
 * @author Gregory Morse
 */
public class A294138 extends DivisorCompositions {

  /** Construct the sequence. */
  public A294138() {
    super((n, d) -> d < n, false);
  }
}
