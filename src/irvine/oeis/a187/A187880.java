package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A187880 Number of n X n matrices over GF(2) that can be used as a kernel to construct a polar code. That is, the number of matrices for which channel polarization occurs.
 * @author Gregory Morse
 */
public class A187880 extends LambdaSequence {

  /** Construct the sequence. */
  public A187880() {
    super(1, A187880::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Integers.SINGLETON.product(0, n - 1, d ->
      Z.TWO.pow(n)
      .subtract(Z.TWO.pow(d))))
      .subtract(new Q(Functions.FACTORIAL.z(n))
      .multiply(new Q(Z.TWO)
      .pow(DivisorAggregate.integer(new Q(Z.valueOf(n)
      .multiply(Z.valueOf(n)
      .subtract(Z.ONE)))
      .divide(new Q(Z.TWO))).longValueExact()))));
  }
}
