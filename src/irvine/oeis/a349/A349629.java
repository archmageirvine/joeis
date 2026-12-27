package irvine.oeis.a349;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A349629 Numerators of the Dirichlet inverse of the abundancy index, sigma(n)/n.
 * @author Gregory Morse
 */
public class A349629 extends Sequence1 {

  private final boolean mDenominator;
  private long mN = 0;

  /**
   * Select the component of the reduced fraction.
   * @param denominator true for denominator
   */
  protected A349629(final boolean denominator) {
    mDenominator = denominator;
  }

  /** Construct the sequence. */
  public A349629() {
    this(false);
  }

  protected Q inverse(final Z p, final int e) {
    // The local inverse of sigma(n)/n has generating polynomial (1-x)(1-x/p).
    return e == 1 ? new Q(p.add(1).negate(), p) : e == 2 ? new Q(Z.ONE, p) : Q.ZERO;
  }

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    Q q = Q.ONE;
    for (final Z p : fs.toZArray()) {
      q = q.multiply(inverse(p, fs.getExponent(p)));
    }
    return mDenominator ? q.den() : q.num();
  }
}
