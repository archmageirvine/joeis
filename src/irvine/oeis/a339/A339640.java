package irvine.oeis.a339;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a001.A001248;
import irvine.oeis.a054.A054270;
import irvine.oeis.a062.A062772;

/**
 * A339640 a(n) = (A062772(n) + A054270(n)) / 2 - A001248(n).
 * @author Gregory Morse
 */
public class A339640 extends LambdaSequence {

  /** Construct the sequence. */
  public A339640() {
    this(DirectSequence.create(new A001248()), DirectSequence.forceCreate(1, new A054270()), DirectSequence.forceCreate(1, new A062772()));
  }

  private A339640(final DirectSequence a001248, final DirectSequence a054270, final DirectSequence a062772) {
    super(1, n -> {
      final Q value = new Q(a062772.a(Z.valueOf(n)).add(a054270.a(Z.valueOf(n))), 2).subtract(a001248.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
