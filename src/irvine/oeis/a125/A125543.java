package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125543 Number of n X n arrays with entries in 1..10 in which adjacent entries differ by 7 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125543 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125543() {
    super(10, 7);
  }
}
