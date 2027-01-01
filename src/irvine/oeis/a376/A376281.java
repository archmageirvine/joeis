package irvine.oeis.a376;

import irvine.oeis.a379.A379336;
import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A376281 Number of pairs (d, k/d), d | k, d &lt; k/d, such that gcd(d, k/d) is not in {1, d, k/d}, where k is in A379336.
 * @author Gregory Morse
 */
public class A376281 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A376281() {
    super(new A379336(), Kind.INCOMPARABLE);
  }
}
