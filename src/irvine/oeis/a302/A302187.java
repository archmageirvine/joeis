package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A302187 Number of 3D walks of type bcc.
 * @author Gregory Morse
 */
public class A302187 extends LambdaSequence {

  /** Construct the sequence. */
  public A302187() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, i -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(i), new Q(i, 2).floor()))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(n).subtract(i), new Q(Z.valueOf(n).subtract(i),
        2).floor()).square())));
  }
}
