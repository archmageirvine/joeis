package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334642 a(n) is the total number of down steps between the first and second up steps in all 2_1-Dyck paths of length 3*n. A 2_1-Dyck path is a lattice path with steps (1, 2), (1, -1) that starts and ends at y = 0 and stays above the line y = -1.
 * @author Gregory Morse
 */
public class A334642 extends LambdaSequence {

  /** Construct the sequence. */
  public A334642() {
    super(0, n -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(0)) : new Q(Functions.BINOMIAL.z(Z.valueOf(3)
        .multiply(n), Z.valueOf(n)).multiply(2), Z.valueOf(n).add(1))
        .subtract(new Q(Functions.BINOMIAL.z(Z.valueOf(3).multiply(n).add(1), Z.valueOf(n)), Z.valueOf(n)
        .add(1))).add(new Q(Functions.BINOMIAL.z(Z.valueOf(n).subtract(1).multiply(3), Z.valueOf(n)
        .subtract(1)).multiply(4), n)).subtract((Z.valueOf(n).equals(Z.valueOf(1)) ? Z.ONE : Z.ZERO)
        .multiply(2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
