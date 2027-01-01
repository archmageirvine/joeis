package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a257.A257105;

/**
 * A351130 Triangular numbers (A000217) whose arithmetic derivative (A003415) is also a triangular number.
 * @author Gregory Morse
 */
public class A351130 extends A257105 {

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A351130() {
    super(1);
  }

  @Override
  protected boolean accept(final long n, final Z d, final Z e) {
    // Differentiate n(n+1) = 2T(n) by the product rule.
    if (n < 1L << 27) {
      // D(m) <= m log2(m)/2, so the discriminant fits in a long here.
      final long twice = d.longValueExact() * (n + 1) + e.longValueExact() * n - n * (n + 1) / 2;
      return Predicates.SQUARE.is(4 * twice + 1);
    }
    return Predicates.TRIANGULAR.is(d.multiply(n + 1).add(e.multiply(n)).subtract(Functions.TRIANGULAR.z(n)).divide2());
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return Functions.TRIANGULAR.z(super.next());
  }
}
