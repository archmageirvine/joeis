package irvine.oeis.a208;

import irvine.oeis.a210.A210479;
import irvine.oeis.transform.PracticalPairCountSequence;

/**
 * A208249 Number of primes p with n &lt; p &lt; 2n, such that p-1 and p+1 are both practical.
 * @author Gregory Morse
 */
public class A208249 extends PracticalPairCountSequence {

  /** Construct the sequence. */
  public A208249() {
    super(1, new A210479(), n -> n + 1, n -> 2 * n);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return true;
  }
}
