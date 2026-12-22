package irvine.oeis.a382;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A382136 Number of triples of non-crossing lattice paths from (0,0) to (n,n) using (1,0) and (0,1) as steps.
 * @author Gregory Morse
 */
public class A382136 extends LambdaSequence {

  /** Construct the sequence. */
  public A382136() {
    super(0, n -> {
      final Q value = Z.valueOf(n).equals(Z.valueOf(0)) ? new Q(Z.valueOf(1)) : new Q(Functions.BINOMIAL.z(Z.valueOf(2)
        .multiply(n).add(1), Z.valueOf(n).subtract(1)).pow(2).multiply(4)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(2).multiply(n), Z.valueOf(n).subtract(1))), Z.valueOf(n)
        .pow(3));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
