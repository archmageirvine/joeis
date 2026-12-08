package irvine.oeis.a251;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251391 Indices of squarefree numbers in A098550.
 * @author Gregory Morse
 */
public class A251391 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251391() {
    super(1, 1, new A098550(), SQUAREFREE);
  }
}
