package irvine.oeis.a327;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A327556 Number of colored integer partitions of 2n using all colors of an n-set such that all parts have different color patterns and a pattern for part i has i colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A327556 extends CentralTermSequence {

  /** Construct the sequence. */
  public A327556() {
    super(0, new A327116());
  }
}
