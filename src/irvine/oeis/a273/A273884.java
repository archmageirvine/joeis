package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273884 Pick any pair of "6" digits in the sequence. Those two "6"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273884 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273884() {
    super(6);
  }
}
