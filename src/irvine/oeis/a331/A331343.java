package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a003.A003418;
import irvine.oeis.a330.A330718;
import irvine.oeis.a330.A330719;

/**
 * A331343 a(n) = lcm(1,2,...,n) * Sum_{k=1..n} (2^(k-1) - 1) / k.
 * @author Gregory Morse
 */
public class A331343 extends LambdaSequence {

  /** Construct the sequence. */
  public A331343() {
    this(DirectSequence.create(new A003418()), DirectSequence.create(new A330718()), DirectSequence.create(new A330719()));
  }

  private A331343(final DirectSequence a003418, final DirectSequence a330718, final DirectSequence a330719) {
    super(1, n -> {
      final Q value = new Q(a003418.a(Z.valueOf(n)).multiply(a330718.a(Z.valueOf(n))), a330719.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
