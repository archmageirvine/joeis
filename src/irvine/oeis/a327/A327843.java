package irvine.oeis.a327;

import irvine.oeis.triangle.CentralTermSequence;

/**
 * A327843 Number of colored integer partitions of 2n using all colors of an n-set such that a color pattern for part i has i distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A327843 extends CentralTermSequence {

  /** Construct the sequence. */
  public A327843() {
    super(0, new A327117());
  }
}
