package irvine.oeis.a347;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A347384 Odd numbers k with such a unitary divisor d that A347381(d) &gt; A347381(k).
 * @author Gregory Morse
 */
public class A347384 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347384() {
    this(new A347381());
  }

  private A347384(final A347381 distance) {
    super(1, 1, new A347381(), (k, value) -> {
      final Z n = Z.valueOf(k);
      final FactorSequence fs = Jaguar.factor(n);
      if (n.isEven() || fs.omega() <= 1) {
        return false;
      }
      for (final Z d : fs.divisors()) {
        if (d.isOne() || d.equals(n) || !d.gcd(n.divide(d)).isOne()) {
          continue;
        }
        if (distance.a(d).compareTo(value) > 0) {
          return true;
        }
      }
      return false;
    });
  }
}
