package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273881 Pick any pair of "3" digits in the sequence. Those two "3"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273881 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273881() {
    super(3);
  }
}
