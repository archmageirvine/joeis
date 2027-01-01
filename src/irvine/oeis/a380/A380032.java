package irvine.oeis.a380;

import irvine.oeis.a126.A126706;
import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A380032 Number of pairs (d, k/d), d | k, d &lt; k/d, such that gcd(d, k/d) &gt; 1 and d | k/d but rad(k/d) does not divide d, where k is in A126706.
 * @author Gregory Morse
 */
public class A380032 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A380032() {
    super(new A126706(), Kind.STRICT_SUPPORT);
  }
}
