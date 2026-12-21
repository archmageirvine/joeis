package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A273161 a(n) = Sum_{k=1..n} C(n-k, floor((n-k)/k)).
 * @author Gregory Morse
 */
public class A273161 extends LambdaSequence {

  /** Construct the sequence. */
  public A273161() {
    super(0, n ->
      Integers.SINGLETON.sum(1, n, i -> Functions.BINOMIAL.z(Z.valueOf(n).subtract(i), new Q(Z.valueOf(n)
        .subtract(i), i).floor())));
  }
}
