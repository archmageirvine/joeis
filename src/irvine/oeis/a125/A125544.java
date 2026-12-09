package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125544 Number of n X n arrays with entries in 1..10 in which adjacent entries differ by 8 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125544 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125544() {
    super(10, 8);
  }
}
