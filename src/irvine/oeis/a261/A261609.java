package irvine.oeis.a261;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a002.A002522;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A261609 Number of composite divisors of n^2+1.
 * @author Gregory Morse
 */
public class A261609 extends SimpleTransformSequence {
  /** Construct the sequence. */
  public A261609() {
    super(1, new A002522().skip(), A261609::compositeDivisors);
  }

  private static Z compositeDivisors(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    return fs.sigma0().subtract(fs.omega() + 1);
  }
}
