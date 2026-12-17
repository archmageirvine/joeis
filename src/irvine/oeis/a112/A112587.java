package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.oeis.LargeDivisorCountSequence;

/**
 * A112587 Numbers m such that phi(m) &lt;= 2*tau(m), where phi=A000010 and tau=A000005.
 * @author Georg Fischer
 */
public class A112587 extends LargeDivisorCountSequence {

  /** Construct the sequence. */
  public A112587() {
    // n/phi(n) <= 2^omega(n) <= tau(n), so n <= 2*tau(n)^2.
    super((k, t) -> Functions.PHI.i(k) <= 2 * t);
  }
}
