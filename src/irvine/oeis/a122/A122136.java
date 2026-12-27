package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A122136 Numerator of Sum[ Prime[k]^2, {k,1,n}] / Product[ Prime[k], {k,1,n}] = Numerator[ A024450[n] / A002110[n] ].
 * @author Gregory Morse
 */
public class A122136 extends LambdaSequence {

  /** Construct the sequence. */
  public A122136() {
    super(1, n ->
      new Q(Integers.SINGLETON.sum(1, n, k -> Functions.PRIME.z(k).square()), Integers.SINGLETON.product(1,
        n, k -> Functions.PRIME.z(k))).num());
  }
}
