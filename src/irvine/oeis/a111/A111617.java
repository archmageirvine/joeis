package irvine.oeis.a111;

import irvine.oeis.FilterPositionSequence;

/**
 * A111617 Where A111616(n)=2.
 * @author Gregory Morse
 */
public class A111617 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A111617() {
    super(1, 1, new A111616(), 2);
  }
}
