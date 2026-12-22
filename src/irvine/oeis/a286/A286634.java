package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A286634 Numerator of the ratio of alternate consecutive prime gaps: Numerator ((prime(n + 3) - prime(n + 2))/(prime(n + 1) - prime(n))).
 * @author Gregory Morse
 */
public class A286634 extends LambdaSequence {

  /** Construct the sequence. */
  public A286634() {
    super(1, n ->
      new Q(Functions.PRIME.z(Z.valueOf(n).add(3)).subtract(Functions.PRIME.z(Z.valueOf(n).add(2))),
        Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n))).num());
  }
}
