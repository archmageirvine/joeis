package irvine.oeis.a380;

import irvine.oeis.a126.A126706;
import irvine.oeis.transform.ComplementaryDivisorPairs;

/**
 * A380691 Number of divisors d | k, d &lt; k/d, such that (d, k/d) are neither unitary nor both coreful, where k is neither squarefree nor prime power (in A126706).
 * @author Gregory Morse
 */
public class A380691 extends ComplementaryDivisorPairs {

  /** Construct the sequence. */
  public A380691() {
    super(new A126706(), Kind.NONCOREFUL);
  }
}
