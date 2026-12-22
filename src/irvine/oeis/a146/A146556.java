package irvine.oeis.a146;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A146556 Natural growth of an aliquot sequence driven by a perfect number 2^(p-1)*((2^p) - 1).
 * @author Gregory Morse
 */
public class A146556 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A146556() {
    super(1, 1, 0, "3");
  }

  @Override
  protected Z compute(final int n) {
    return Functions.SIGMA.z(1, a(n - 1)).multiply(2).subtract(a(n - 1));
  }
}
