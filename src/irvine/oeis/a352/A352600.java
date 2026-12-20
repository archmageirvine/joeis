package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a121.A121571;

/**
 * A352600 Number of positive integers that are not the sum of n-th powers of distinct primes.
 * @author Georg Fischer
 */
public class A352600 extends LambdaSequence {

  /** Construct the sequence. */
  public A352600() {
    super(1, n -> Z.valueOf(A121571.gaps(Math.toIntExact(n)).bitCount()));
  }
}
