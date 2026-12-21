package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328169 GCD of the prime indices of n, all plus 1.
 * @author Gregory Morse
 */
public class A328169 extends LambdaSequence {

  /** Construct the sequence. */
  public A328169() {
    super(1, n -> new PrimeIndexPartition(Z.valueOf(n)).gcd(1));
  }
}
