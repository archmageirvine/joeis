package irvine.oeis.a331;

import irvine.oeis.DivisorCompositions;

/**
 * A331979 Number of compositions (ordered partitions) of n into distinct nontrivial divisors of n.
 * @author Gregory Morse
 */
public class A331979 extends DivisorCompositions {

  /** Construct the sequence. */
  public A331979() {
    super((n, d) -> d > 1 && d < n, true);
  }
}
