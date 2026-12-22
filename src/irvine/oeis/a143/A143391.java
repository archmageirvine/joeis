package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.ConstantOrderRecurrence;

/**
 * A143391 A binomial recursion sequence: a(n+1) = binomial(a(n),n), with a(1) = 4.
 * @author Gregory Morse
 */
public class A143391 extends ConstantOrderRecurrence {

  /** Construct the sequence. */
  public A143391() {
    super(1, 1, 1, "4");
  }

  @Override
  protected Z compute(final int n) {
    return Functions.BINOMIAL.z(a(n), Z.valueOf(n));
  }
}
