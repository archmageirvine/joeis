package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354157 Numerator of generalized Catalan number c_3(n) (see Comments).
 * @author Gregory Morse
 */
public class A354157 extends LambdaSequence {

  /** Construct the sequence. */
  public A354157() {
    super(0, n ->
      new Q(1, 3).multiply(new Q(Z.ONE).divide(new Q(Z.valueOf(n)).add(new Q(1, 3))))
        .multiply(Rationals.SINGLETON.product(0, Z.valueOf(n).subtract(1).longValueExact(),
        i -> new Q(Z.valueOf(n).add(i)).add(new Q(1, 3)))).divide(Functions.FACTORIAL.z(n)).num());
  }
}
