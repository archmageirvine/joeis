package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A344589 Number of divisors d of n for which A011772(d) &lt; A011772(n), where A011772(n) is the smallest number m such that m(m+1)/2 is divisible by n.
 * such that m(m+1)/2 is divisible by n.
 * @author Gregory Morse
 */
public class A344589 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A344589() {
    super(1, new A344590(), (n, v) -> Functions.SIGMA0.z(n).subtract(v));
  }
}
