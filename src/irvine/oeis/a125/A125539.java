package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125539 Number of n X n arrays with entries in 1..8 in which adjacent entries differ by 5 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125539 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125539() {
    super(8, 5);
  }
}
