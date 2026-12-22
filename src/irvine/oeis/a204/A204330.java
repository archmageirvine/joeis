package irvine.oeis.a204;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A204330 a(n) is the number of k satisfying 1 &lt;= k &lt;= n and such that floor(sqrt(k)) divides k.
 * @author Gregory Morse
 */
public class A204330 extends LambdaSequence {

  /** Construct the sequence. */
  public A204330() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> !Z.valueOf(k)
        .mod(Functions.SQRT.z(k)).isZero() ? Z.ZERO : Z.ONE));
  }
}
