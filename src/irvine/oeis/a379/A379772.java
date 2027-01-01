package irvine.oeis.a379;

import irvine.oeis.a378.A378767;
import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A379772 Number of pairs (d, k/d), d | k, d &lt; k/d, such that gcd(d, k/d) is not in {1, d, k/d} and either rad(d) | k/d or rad(k/d) | d, where k = A378767(n).
 * @author Gregory Morse
 */
public class A379772 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A379772() {
    super(new A378767(), Kind.NESTED_SUPPORTS);
  }
}
