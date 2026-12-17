package irvine.oeis.a176;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A176072 Primes of the form 3^k + 2^k + k + 1.
 * @author Georg Fischer
 */
public class A176072 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A176072() {
    super(new LambdaSequence(1, k -> Z.THREE.pow(k).add(Z.TWO.pow(k)).add(k + 1)));
  }
}
