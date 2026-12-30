package irvine.oeis.a249;

import irvine.oeis.FilterPositionSequence;

/**
 * A249341 Positions of ones in A249337; positions of zeros in A249072.
 * @author Gregory Morse
 */
public class A249341 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A249341() {
    super(1, 1, new A249337(), 1);
  }
}
