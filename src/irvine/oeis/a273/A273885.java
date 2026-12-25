package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273885 Pick any pair of "7" digits in the sequence. Those two "7"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273885 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273885() {
    super(7);
  }
}
