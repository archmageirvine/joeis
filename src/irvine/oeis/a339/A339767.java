package irvine.oeis.a339;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A339767
 * @author Gregory Morse
 */
public class A339767 extends LambdaSequence {

  private static Z difference(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] p = fs.toZArray();
    return p[p.length - 1].multiply2().subtract(fs.sopfr());
  }

  /** Construct the sequence. */
  public A339767() {
    super(2, A339767::difference);
  }
}
