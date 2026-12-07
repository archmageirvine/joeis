package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251238 Indices of odd numbers in A098550.
 * @author Gregory Morse
 */
public class A251238 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251238() {
    super(1, 1, new A098550(), ODD);
  }
}
