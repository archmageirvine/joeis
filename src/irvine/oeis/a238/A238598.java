package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238598 Largest integer k such that n &gt;= k^2-k-1 = A165900(k).
 * @author Gregory Morse
 */
public class A238598 extends LambdaSequence {

  /** Construct the sequence. */
  public A238598() {
    super(0, n ->
      new Q(Functions.SQRT.z(Z.FOUR.multiply(n).add(8)), 2).ceiling()
        .subtract(Z.valueOf(n).equals(Z.ONE) ? Z.ONE : Z.ZERO));
  }
}
