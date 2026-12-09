package irvine.oeis.a347;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A347390 Odd numbers k that can be factored to such a pair of coprime factors x and y that A347381(k) &lt; min(A347381(x), A347381(y)).
 * min(A347381(x), A347381(y)).
 * @author Gregory Morse
 */
public class A347390 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347390() {
    this(new A347381());
  }

  private A347390(final A347381 distance) {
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
        if (distance.a(d).compareTo(value) > 0 && distance.a(n.divide(d)).compareTo(value) > 0) {
          return true;
        }
      }
      return false;
    });
  }
}
