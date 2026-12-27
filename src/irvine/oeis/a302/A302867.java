package irvine.oeis.a302;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302867 a(n) is the sum of remainders n mod p, over primes p for which n falls between p and p+p^2.
 * @author Gregory Morse
 */
public class A302867 extends LambdaSequence {

  /** Construct the sequence. */
  public A302867() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Z.valueOf(n).mod(Z.valueOf(k))
        .multiply(Z.valueOf(k).isProbablePrime() ? Z.ONE : Z.ZERO).multiply((Z.valueOf(n)
        .compareTo(Z.valueOf(k).square().add(k)) <= 0) ? Z.ONE : Z.ZERO)));
  }
}
