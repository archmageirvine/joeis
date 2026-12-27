package irvine.oeis.a198;

import irvine.oeis.a006.A006881;
import irvine.oeis.recur.CoprimePairSums;

/**
 * A198255 Number of ways to write n as the sum of two coprime squarefree semiprimes.
 * @author Gregory Morse
 */
public class A198255 extends CoprimePairSums {

  /** Construct the sequence. */
  public A198255() {
    super(1, new A006881());
  }
}
