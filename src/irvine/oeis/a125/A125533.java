package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125533 Number of n X n arrays with entries in 1..5 in which adjacent entries differ by 2 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125533 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125533() {
    super(5, 2);
  }
}
