package irvine.oeis.a284;

import irvine.oeis.DivisorCompositions;

/**
 * A284466 Number of compositions (ordered partitions) of n into odd divisors of n.
 * @author Gregory Morse
 */
public class A284466 extends DivisorCompositions {

  /** Construct the sequence. */
  public A284466() {
    super((n, d) -> (d & 1) != 0, false);
  }
}
