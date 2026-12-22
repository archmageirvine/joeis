package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119978 Denominator of the n-th Artin product.
 * @author Gregory Morse
 */
public class A119978 extends LambdaSequence {

  /** Construct the sequence. */
  public A119978() {
    super(1, n ->
      Rationals.SINGLETON.product(1, n, k -> new Q(Z.ONE).subtract(new Q(1, Functions.PRIME.z(k)
        .multiply(Functions.PRIME.z(k).subtract(1))))).den());
  }
}
