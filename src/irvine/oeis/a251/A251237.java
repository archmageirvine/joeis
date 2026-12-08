package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251237 Indices of even numbers in A098550.
 * @author Gregory Morse
 */
public class A251237 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251237() {
    super(1, 1, new A098550(), EVEN);
  }
}
