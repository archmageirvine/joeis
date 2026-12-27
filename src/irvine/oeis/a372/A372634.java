package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A372634 Numerators of the reduced fraction of all rational number representations (a/b, with a and b being integers) which can themselves be reduced by at least one common prime factor of at most prime(n).
 * @author Gregory Morse
 */
public class A372634 extends LambdaSequence {

  /** Construct the sequence. */
  public A372634() {
    super(1, n ->
      new Q(Z.ONE).subtract(Rationals.SINGLETON.product(1, n, k -> new Q(Functions.PRIME.z(k).square()
        .subtract(1), Functions.PRIME.z(k).square()))).num());
  }
}
