package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126081 a(n) = number of k, 1 &lt;= k &lt;= n, such that k divides ceiling(n/k).
 * @author Gregory Morse
 */
public class A126081 extends LambdaSequence {

  /** Construct the sequence. */
  public A126081() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Functions.SQRT.z(Z.valueOf(n).subtract(1)).add(2)
        .subtract(1).longValueExact(), i -> (new Q(n, i).ceiling().mod(Z.valueOf(i))
        .compareTo(Z.ONE) < 0) ? Z.ONE : Z.ZERO).add(1));
  }
}
