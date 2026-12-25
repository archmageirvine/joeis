package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273887 Pick any pair of "9" digits in the sequence. Those two "9"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273887 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273887() {
    super(9);
  }
}
