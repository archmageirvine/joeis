package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A220280 The reluctant sequence for A002260.
 * @author Gregory Morse
 */
public class A220280 extends LambdaSequence {

  private static Z column(final Z n) {
    final Z row = Functions.SQRT.z(n.multiply(8).subtract(7)).subtract(1).divide2();
    return n.subtract(row.multiply(row.add(1)).divide2());
  }

  /** Construct the sequence. */
  public A220280() {
    super(1, n -> column(column(Z.valueOf(n))));
  }
}
