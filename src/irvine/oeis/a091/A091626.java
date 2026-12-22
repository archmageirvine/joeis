package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091626 Number of ordered integer pairs (b,c) with 0 &lt;= b, c &lt;= n such that both roots of x^2+bx+c=0 are integers.
 * @author Gregory Morse
 */
public class A091626 extends LambdaSequence {

  /** Construct the sequence. */
  public A091626() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Integers.SINGLETON.sum(1,
        Functions.SQRT.z(n).longValueExact(), i -> new Q(n, i).floor()).add(n)
        .subtract(new Q(Functions.SQRT.z(n).multiply(Functions.SQRT.z(n).subtract(1)), 2).floor()));
  }
}
