package irvine.oeis.a344;

import irvine.oeis.a011.A011772;
import irvine.oeis.a354.A354991;

/**
 * A344590 Number of divisors d of n for which A011772(d) = A011772(n), where A011772(n) is the smallest number m such that m(m+1)/2 is divisible by n.
 * such that m(m+1)/2 is divisible by n.
 * @author Gregory Morse
 */
public class A344590 extends A354991 {

  /** Construct the sequence. */
  public A344590() {
    super(new A011772());
  }
}
