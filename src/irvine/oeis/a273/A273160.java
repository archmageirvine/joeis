package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A273160 a(n) = Sum_{k=1..n} C(n, floor((n-k)/k)).
 * @author Gregory Morse
 */
public class A273160 extends LambdaSequence {

  /** Construct the sequence. */
  public A273160() {
    super(0, n ->
      Integers.SINGLETON.sum(1, n, i -> Functions.BINOMIAL.z(Z.valueOf(n), new Q(Z.valueOf(n).subtract(i),
        i).floor())));
  }
}
