package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a347.A347381;

/**
 * A374204 a(n) is the minimum value of A347381 that it obtains among divisors of n larger than 1. By convention a(1) = 0.
 * a(1) = 0.
 * @author Gregory Morse
 */
public class A374204 extends CachedSequence {

  /** Construct the sequence. */
  public A374204() {
    this(new CachedSequence(1, new A347381()::a));
  }

  private A374204(final CachedSequence distance) {
    super(1, n -> {
      Z min = distance.a(n);
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.isOne() || d.equals(n)) {
          continue;
        }
        final Z value = distance.a(d);
        min = min == null ? value : min.min(value);
        if (min.isZero()) {
          return Z.ZERO;
        }
      }
      return min == null ? Z.ZERO : min;
    });
  }
}
