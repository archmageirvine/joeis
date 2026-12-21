package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091031 Third to last entries in rows of array A090452 (scaled (3,2)-Stirling2).
 * @author Gregory Morse
 */
public class A091031 extends LambdaSequence {

  /** Construct the sequence. */
  public A091031() {
    super(2, n -> {
      final Q value = new Q(Z.valueOf(n).pow(2).multiply(9).subtract(Z.valueOf(19).multiply(n)).add(8)
        .multiply(Z.valueOf(n).subtract(1)).multiply(Functions.CATALAN.z(Z.valueOf(n))), Z.valueOf(2)
        .multiply(n).subtract(1).multiply(4));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
