package irvine.oeis.a220;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a008.A008991;
import irvine.oeis.a008.A008992;

/**
 * A220002 Numerators of the coefficients of an asymptotic expansion in even powers of the Catalan numbers.
 * @author Gregory Morse
 */
public class A220002 extends LambdaSequence {

  /** Construct the sequence. */
  public A220002() {
    this(DirectSequence.forceCreate(0, new A008991()), DirectSequence.forceCreate(0, new A008992()), DirectSequence.forceCreate(0, new A220371()));
  }

  private A220002(final DirectSequence a008991, final DirectSequence a008992, final DirectSequence a220371) {
    super(0, n -> {
      final Q value = new Q(Z.NEG_ONE.pow(n).multiply(a220371.a(Z.valueOf(n))).multiply(a008991.a(Z.valueOf(n))),
        a008992.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
