package irvine.oeis.a326;

import irvine.oeis.FilterPositionSequence;

/**
 * A326621 Numbers n such that the average of the set of distinct prime indices of n is an integer.
 * @author Gregory Morse
 */
public class A326621 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326621() {
    super(1, 2, new A326620(), 1);
  }
}
