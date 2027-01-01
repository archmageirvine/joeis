package irvine.oeis.a168;

import irvine.oeis.PairSumSequence;
import irvine.oeis.a005.A005231;

/**
 * A168226 Even numbers which are the sum of two odd abundant numbers.
 * @author Gregory Morse
 */
public class A168226 extends PairSumSequence {

  /** Construct the sequence. */
  public A168226() {
    super(new A005231());
  }
}
