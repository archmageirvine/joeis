package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrimeIndexDivisorProfile;

/**
 * A324190 Number of distinct values A297167 obtains over the divisors &gt; 1 of n; a(1) = 0.
 * @author Gregory Morse
 */
public class A324190 extends LambdaSequence {

  /** Construct the sequence. */
  public A324190() {
    super(1, n -> Z.valueOf(PrimeIndexDivisorProfile.of(Z.valueOf(n)).size()));
  }
}
