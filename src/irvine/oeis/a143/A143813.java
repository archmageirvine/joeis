package irvine.oeis.a143;

import irvine.oeis.PairSumSequence;
import irvine.oeis.a001.A001694;

/**
 * A143813 Sum of two powerful numbers greater than 1.
 * @author Gregory Morse
 */
public class A143813 extends PairSumSequence {

  /** Construct the sequence. */
  public A143813() {
    super(new A001694().skip(1));
  }
}
