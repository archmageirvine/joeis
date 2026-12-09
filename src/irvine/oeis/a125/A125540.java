package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125540 Number of n X n arrays with entries in 1..8 in which adjacent entries differ by 6 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125540 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125540() {
    super(8, 6);
  }
}
