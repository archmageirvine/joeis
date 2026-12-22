package irvine.oeis.a146;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A146167 Number of odd squarefree semiprimes (A046388) &lt;= n.
 * @author Gregory Morse
 */
public class A146167 extends LambdaSequence {

  /** Construct the sequence. */
  public A146167() {
    super(1, n ->
      (Z.valueOf(n).compareTo(Z.THREE) > 0) ? Integers.SINGLETON.sum(2,
        Functions.PRIME_PI.z(Functions.SQRT.z(n)).longValueExact(), i -> Functions.PRIME_PI.z(new Q(n,
        Functions.PRIME.z(i)).floor()).subtract(i).add(1))
        .subtract(Functions.PRIME_PI.z(Functions.SQRT.z(n))).add(1) : Z.ZERO);
  }
}
