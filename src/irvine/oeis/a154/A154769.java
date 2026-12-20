package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a118.A118385;
import irvine.oeis.prime.LargePrimePredicate;

/**
 * A154769 Zeroless primes with consecutive digits (1,..,9) starting with 1.
 * @author Georg Fischer
 */
public class A154769 extends FilterSequence {

  /** Construct the sequence. */
  public A154769() {
    super(1, new A118385(1, new LambdaSequence(0, n -> Z.valueOf(1 + n % 9)), 10), new LargePrimePredicate());
  }
}
