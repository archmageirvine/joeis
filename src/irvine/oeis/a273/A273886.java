package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273886 Pick any pair of "8" digits in the sequence. Those two "8"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273886 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273886() {
    super(8);
  }
}
