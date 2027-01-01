package irvine.oeis.a360;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360459 Two times the median of the multiset of prime factors of n; a(1) = 2.
 * @author Gregory Morse
 */
public class A360459 extends LambdaSequence {

  /** Construct the sequence. */
  public A360459() {
    super(1, n -> {
      if (n == 1) {
        return Z.TWO;
      }
      final FactorSequence fs = Jaguar.factor(n);
      final long middle = fs.bigOmega() / 2;
      long count = 0;
      Z prev = Z.ZERO;
      for (final Z p : fs.toZArray()) {
        count += fs.getExponent(p);
        if (count > middle) {
          return p.add(prev.isZero() ? p : prev);
        }
        if (count == middle && (fs.bigOmega() & 1) == 0) {
          prev = p;
        }
      }
      throw new IllegalStateException();
    });
  }
}
