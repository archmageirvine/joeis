package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125545 Number of n X n arrays with entries in 1..11 in which adjacent entries differ by 8 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125545 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125545() {
    super(11, 8);
  }
}
