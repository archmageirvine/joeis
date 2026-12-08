package irvine.oeis.a119;

import irvine.oeis.FilterPositionSequence;

/**
 * A119848 Positions where A119842 is not zero.
 * @author Gregory Morse
 */
public class A119848 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A119848() {
    super(1, new A119842(), NONZERO);
  }
}
