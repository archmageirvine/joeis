package irvine.oeis.a309;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000120;
import irvine.oeis.a029.A029931;
import irvine.oeis.a070.A070939;

/**
 * A309983 Numbers resulting from adding the exponents of 2 associated with the "1" terms of their binary representation and subtracting the exponents of 2 associated with the "0" terms of their binary representation.
 * @author Gregory Morse
 */
public class A309983 extends LambdaSequence {

  /** Construct the sequence. */
  public A309983() {
    this(DirectSequence.create(new A000120()), DirectSequence.forceCreate(0, new A029931()), DirectSequence.create(new A070939()));
  }

  private A309983(final DirectSequence a000120, final DirectSequence a029931, final DirectSequence a070939) {
    super(1, n -> {
      final Q value = new Q(a029931.a(Z.valueOf(n)).subtract(a000120.a(Z.valueOf(n))).multiply(2))
        .subtract(new Q(a070939.a(Z.valueOf(n)).multiply(a070939.a(Z.valueOf(n)).subtract(1)), 2));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
