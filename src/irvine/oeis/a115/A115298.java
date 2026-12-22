package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A115298 Row sums of A115297.
 * @author Gregory Morse
 */
public class A115298 extends LambdaSequence {

  /** Construct the sequence. */
  public A115298() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Z.valueOf(n).add(1).longValueExact(), k -> Functions.PRIME.z(k)
        .subtract(Functions.PRIME.z(new Q(k, 2).ceiling()))));
  }
}
