package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125536 Number of n X n arrays with entries in 1..6 in which adjacent entries differ by 4 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125536 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125536() {
    super(6, 4);
  }
}
