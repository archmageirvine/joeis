package irvine.oeis.a175;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a055.A055086;
import irvine.oeis.a322.A322832;

/**
 * A175381 A positive integer k is included if all positive integers that, when written in binary, occur as substrings in binary k divide k.
 * @author Gregory Morse
 */
public class A175381 extends LambdaSequence {

  /** Construct the sequence. */
  public A175381() {
    this(DirectSequence.forceCreate(0, new A055086()), DirectSequence.forceCreate(0, new A322832()));
  }

  private A175381(final DirectSequence a055086, final DirectSequence a322832) {
    super(1, n -> {
      final Q value = new Q(Z.valueOf(2).pow(a322832.a(Z.valueOf(n).subtract(1))).add(Z.valueOf(2)
        .pow(a055086.a(Z.valueOf(n).subtract(1)))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
