package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A220747 a(n) = (2*n+1)!! / ((floor((n-1)/3)*2+1))!!.
 * @author Gregory Morse
 */
public class A220747 extends LambdaSequence {

  /** Construct the sequence. */
  public A220747() {
    super(0, n -> {
      final Q value = new Q(Functions.MULTIFACTORIAL.z(2, Z.valueOf(2).multiply(n).add(1).longValueExact()),
        Functions.MULTIFACTORIAL.z(2, new Q(Z.valueOf(n).subtract(1), 3).floor().multiply(2)
        .add(1).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
