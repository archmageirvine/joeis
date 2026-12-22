package irvine.oeis.a111;

import irvine.oeis.FilterPositionSequence;

/**
 * A111622 Numbers k &gt;= 1 such that A111621(k+1) = 2.
 * @author Gregory Morse
 */
public class A111622 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A111622() {
    super(1, 1, new A111621(), 2);
  }
}
