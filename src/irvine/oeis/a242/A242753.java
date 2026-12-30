package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A242753 Number of ordered ways to write n = k + m with 0 &lt; k &lt;= m such that the inverse of k mod prime(k) among 1, ..., prime(k) - 1 is prime and the inverse of m mod prime(m) among 1, ..., prime(m) - 1 is also prime.
 * @author Gregory Morse
 */
public class A242753 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A242753() {
    super(1, k -> k > 0 && Z.valueOf(k).modInverse(Functions.PRIME.z(k)).isProbablePrime());
  }
}
