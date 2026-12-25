package irvine.oeis.a266;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A266715 Number of k &lt;= floor(n/2) such that (n mod k) is prime.
 * @author Gregory Morse
 */
public class A266715 extends LambdaSequence {

  /** Construct the sequence. */
  public A266715() {
    super(1, n -> Integers.SINGLETON.sum(1, n / 2,
      k -> Z.valueOf(n % k).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
