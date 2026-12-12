package irvine.oeis.a329;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329902 Primorial deflation of the n-th highly composite number: the unique integer k such that A108951(k) = A002182(n).
 * @author Gregory Morse
 */
public class A329902 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329902() {
    super(new StreamingHighlyCompositeNumbers(), A329902::deflate);
  }

  private static Z deflate(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    int last = 0;
    Z result = Z.ONE;
    for (int k = primes.length - 1; k >= 0; --k) {
      final Z p = primes[k];
      final int e = fs.getExponent(p);
      result = result.multiply(p.pow(e - last));
      last = e;
    }
    return result;
  }
}
