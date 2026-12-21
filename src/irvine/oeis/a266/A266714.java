package irvine.oeis.a266;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A266714 Number of k &lt;= n such that (n mod k) is prime.
 * @author Gregory Morse
 */
public class A266714 extends LambdaSequence {

  /** Construct the sequence. */
  public A266714() {
    super(1, n ->
      Integers.SINGLETON.sum(2, n, k -> Z.valueOf(n)
        .mod(Z.valueOf(k)).isProbablePrime() ? Z.ONE : Z.ZERO));
  }
}
