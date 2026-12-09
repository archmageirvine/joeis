package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125537 Number of n X n arrays with entries in 1..7 in which adjacent entries differ by 4 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125537 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125537() {
    super(7, 4);
  }
}
