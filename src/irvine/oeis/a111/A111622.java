package irvine.oeis.a111;

import irvine.oeis.FilterPositionSequence;

/**
 * A111622 Where A111621(n)=2.
 * @author Gregory Morse
 */
public class A111622 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A111622() {
    super(1, 1, new A111621(), 2);
  }
}
