package irvine.oeis.a075;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A075984 Primes of the form n^5 + 6^n.
 * @author Georg Fischer
 */
public class A075984 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A075984() {
    super(new LambdaSequence(1, n -> Z.valueOf(n).pow(5).add(Z.SIX.pow(n))));
  }
}
