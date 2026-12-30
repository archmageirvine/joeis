package irvine.oeis.a172;

import irvine.oeis.ConsecutiveBlockSumSequence;
import irvine.oeis.a000.A000796;

/**
 * A172406 Sum of successive digits of  Pi - 3  by 10 terms.
 * @author Gregory Morse
 */
public class A172406 extends ConsecutiveBlockSumSequence {

  /** Construct the sequence. */
  public A172406() {
    super(1, new A000796().skip(), 10);
  }
}
