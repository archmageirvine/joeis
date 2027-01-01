package irvine.oeis.a304;

import irvine.oeis.FilterPositionSequence;

/**
 * A304634 Numbers n with prime omicron 2, meaning A304465(n) = 2.
 * @author Gregory Morse
 */
public class A304634 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A304634() {
    super(1, 1, new A304465(), 2);
  }
}
