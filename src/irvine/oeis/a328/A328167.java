package irvine.oeis.a328;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328167 GCD of the prime indices of n, all minus 1.
 * @author Gregory Morse
 */
public class A328167 extends LambdaSequence {

  /** Construct the sequence. */
  public A328167() {
    super(1, n -> new PrimeIndexPartition(Z.valueOf(n)).gcd(-1));
  }
}
