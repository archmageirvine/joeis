package irvine.oeis.a245;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A245500 Concatenation of multiplicities of prime divisors of highly composite numbers A002182(n).
 * @author Gregory Morse
 */
public class A245500 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A245500() {
    super(new StreamingHighlyCompositeNumbers(), A245500::concat);
  }

  private static Z concat(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final StringBuilder builder = new StringBuilder();
    for (final Z p : fs.toZArray()) {
      builder.append(fs.getExponent(p));
    }
    return builder.length() == 0 ? Z.ZERO : new Z(builder.toString());
  }
}
