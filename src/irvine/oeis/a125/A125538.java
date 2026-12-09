package irvine.oeis.a125;

import irvine.oeis.BoundedAdjacentDifferenceGridSequence;

/**
 * A125538 Number of n X n arrays with entries in 1..7 in which adjacent entries differ by 5 or less (adjacent means in x or y directions).
 * @author Gregory Morse
 */
public class A125538 extends BoundedAdjacentDifferenceGridSequence {

  /** Construct the sequence. */
  public A125538() {
    super(7, 5);
  }
}
