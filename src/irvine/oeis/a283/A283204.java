package irvine.oeis.a283;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A283204 Numbers of the form x^2 + y^2 with x and y integers such that x + 2*y is a square.
 * @author Gregory Morse
 */
public class A283204 extends Sequence1 {

  private final int mCoefficient;
  private int mN = -1;

  protected A283204(final int coefficient) {
    mCoefficient = coefficient;
  }

  /** Construct the sequence. */
  public A283204() {
    this(2);
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      for (long y = 0; y * y <= mN; ++y) {
        final long r = mN - y * y;
        final long x = Functions.SQRT.l(r);
        // Negating both coordinates allows either sign of the linear form.
        if (x * x == r && (Predicates.SQUARE.is(x + mCoefficient * y) || Predicates.SQUARE.is(Math.abs(x - mCoefficient * y)))) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
