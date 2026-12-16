package irvine.oeis.a367;

import irvine.oeis.InverseSequence;

/**
 * A367913 Least number k such that there are exactly n ways to choose a multiset consisting of a binary index of each binary index of k.
 * @author Gregory Morse
 */
public class A367913 extends InverseSequence {

  /** Construct the sequence. */
  public A367913() {
    super(1, 1, new A367912().skip(), 1);
  }
}
