package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125547 Number of n X n arrays with entries in 1..12 in which adjacent entries differ by 9 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125547 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125547() {
    super(12, 9);
  }
}
