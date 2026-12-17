package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A273942 Primes of the form 3^k + k.
 * @author Georg Fischer
 */
public class A273942 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A273942() {
    super(new LambdaSequence(1, n -> Z.THREE.pow(n).add(n)));
  }
}
