package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A291879 Number of monomials of the Schubert polynomial of the permutation 351624 tensor 1^n.
 * @author Gregory Morse
 */
public class A291879 extends LambdaSequence {

  /** Construct the sequence. */
  public A291879() {
    super(0, n -> {
      final Q value = new Q(Integers.SINGLETON.product(1, Z.valueOf(n).subtract(1).longValueExact(),
        k -> Functions.FACTORIAL.z(k)).pow(5).multiply(Integers.SINGLETON.product(1, Z.valueOf(3)
        .multiply(n).subtract(1).longValueExact(), k -> Functions.FACTORIAL.z(k)).pow(2))
        .multiply(Integers.SINGLETON.product(1, Z.valueOf(5).multiply(n).subtract(1).longValueExact(),
        k -> Functions.FACTORIAL.z(k))), Integers.SINGLETON.product(1, Z.valueOf(2).multiply(n)
        .subtract(1).longValueExact(), k -> Functions.FACTORIAL.z(k)).pow(4)
        .multiply(Integers.SINGLETON.product(1, Z.valueOf(4).multiply(n).subtract(1).longValueExact(),
        k -> Functions.FACTORIAL.z(k)).pow(2)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
