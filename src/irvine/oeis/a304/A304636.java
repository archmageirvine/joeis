package irvine.oeis.a304;

import irvine.oeis.FilterPositionSequence;

/**
 * A304636 Numbers n with prime omicron 3, meaning A304465(n) = 3.
 * @author Gregory Morse
 */
public class A304636 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A304636() {
    super(1, 1, new A304465(), 3);
  }
}
