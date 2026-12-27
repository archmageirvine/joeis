package irvine.oeis.a088;

import irvine.oeis.a001.A001358;
import irvine.oeis.recur.CoprimePairSums;

/**
 * A088183 Number of ways to write n as a sum of two coprime semiprimes.
 * @author Gregory Morse
 */
public class A088183 extends CoprimePairSums {

  /** Construct the sequence. */
  public A088183() {
    super(1, new A001358());
  }
}
