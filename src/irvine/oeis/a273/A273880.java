package irvine.oeis.a273;

import irvine.oeis.base.DistinctDigitDistanceSequence;

/**
 * A273880 Pick any pair of "2" digits in the sequence. Those two "2"s are separated by k digits. This is the lexicographically earliest sequence of distinct terms in which all the resulting values of k are distinct.
 * @author Gregory Morse
 */
public class A273880 extends DistinctDigitDistanceSequence {

  /** Construct the sequence. */
  public A273880() {
    super(2);
  }
}
