package irvine.oeis.a289;

import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A289508 a(n) is the GCD of the indices j for which the j-th prime p_j divides n.
 * @author Gregory Morse
 */
public class A289508 extends LambdaSequence {

  /** Construct the sequence. */
  public A289508() {
    super(1, n -> new PrimeIndexPartition(Z.valueOf(n)).gcd(0));
  }
}
