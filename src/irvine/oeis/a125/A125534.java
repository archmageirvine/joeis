package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125534 Number of n X n arrays with entries in 1..5 in which adjacent entries differ by 3 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125534 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125534() {
    super(5, 3);
  }
}
