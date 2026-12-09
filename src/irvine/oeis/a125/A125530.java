package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125530 Number of n X n arrays with entries in 1..3 in which adjacent entries differ by 1 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125530 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125530() {
    super(3, 1);
  }
}
