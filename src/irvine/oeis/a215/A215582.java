package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A215582 The number of proper mergings of two n-antichains.
 * @author Gregory Morse
 */
public class A215582 extends LambdaSequence {

  /** Construct the sequence. */
  public A215582() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> Rationals.SINGLETON.sum(0, n, j -> Rationals.SINGLETON.sum(0, n,
        i -> Z.valueOf(i).add(j).add(k).equals(Z.valueOf(n)) ? new Q(Functions.FACTORIAL.z(n),
        Functions.FACTORIAL.z(i).multiply(Functions.FACTORIAL.z(j)).multiply(Functions.FACTORIAL.z(k)))
        .multiply(Z.NEG_ONE.pow(k)).multiply(Z.ONE.shiftLeft(i).add(Z.ONE.shiftLeft(j)).subtract(1)
        .pow(n)) : new Q(Z.valueOf(0)))));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
