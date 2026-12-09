package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125532 Number of n X n arrays with entries in 1..4 in which adjacent entries differ by 2 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125532 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125532() {
    super(4, 2);
  }
}
