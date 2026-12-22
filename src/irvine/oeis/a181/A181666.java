package irvine.oeis.a181;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a055.A055086;
import irvine.oeis.a082.A082375;

/**
 * A181666 Numbers whose odd part is of the form (4^k-1)/3.
 * @author Gregory Morse
 */
public class A181666 extends LambdaSequence {

  /** Construct the sequence. */
  public A181666() {
    this(DirectSequence.forceCreate(0, new A055086()), DirectSequence.forceCreate(0, new A082375()));
  }

  private A181666(final DirectSequence a055086, final DirectSequence a082375) {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(2).pow(a055086.a(Z.valueOf(n).subtract(1))).multiply(4).subtract(Z.valueOf(2)
        .pow(a082375.a(Z.valueOf(n).subtract(1)))), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
