package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273883 Pick any pair of "5" digits in the sequence. Those two "5"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273883 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273883() {
    super(5);
  }
}
