package irvine.oeis.a288;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a007.A007602;
import irvine.oeis.a360.A360075;

/**
 * A288069 Quotients obtained when the Zuckerman numbers are divided by the product of their digits.
 * @author Gregory Morse
 */
public class A288069 extends LambdaSequence {

  /** Construct the sequence. */
  public A288069() {
    this(DirectSequence.forceCreate(1, new A007602()), DirectSequence.forceCreate(1, new A360075()));
  }

  private A288069(final DirectSequence a007602, final DirectSequence a360075) {
    super(1, n -> {
      final Q value = new Q(a007602.a(Z.valueOf(n)), a360075.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
