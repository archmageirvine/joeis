package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.cr.Convergents;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Primitive triples giving Pythagorean approximations to a real number.
 * @author Gregory Morse
 */
public class PythagoreanApproximationSequence extends Sequence1 {

  /** Component of the primitive triple. */
  public enum Component {
    /** Denominator of the approximation. */
    DENOMINATOR,
    /** Numerator of the approximation. */
    NUMERATOR,
    /** Hypotenuse. */
    HYPOTENUSE
  }

  private final Convergents mConvergents;
  private final Component mComponent;

  /**
   * Construct the sequence.
   * @param r number to approximate
   * @param component component to return
   */
  public PythagoreanApproximationSequence(final CR r, final Component component) {
    mConvergents = new Convergents(r.add(CR.ONE.add(r.square()).sqrt()));
    mComponent = component;
  }

  @Override
  public Z next() {
    final Q q = mConvergents.next();
    final Z u = q.num();
    final Z v = q.den();
    // Coprimality leaves only a possible common factor of two.
    final int shift = u.isOdd() && v.isOdd() ? 1 : 0;
    switch (mComponent) {
      case DENOMINATOR:
        return u.multiply(v).shiftLeft(1 - shift);
      case NUMERATOR:
        return u.square().subtract(v.square()).shiftRight(shift);
      case HYPOTENUSE:
        return u.square().add(v.square()).shiftRight(shift);
      default:
        throw new UnsupportedOperationException();
    }
  }
}
