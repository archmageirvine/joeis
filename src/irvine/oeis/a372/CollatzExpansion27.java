package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * Reduced and expanded odd trajectories starting at 27.
 * @author Gregory Morse
 */
class CollatzExpansion27 extends Sequence0 {

  enum Mode {
    REDUCED, VALUE, VALUATION, LOG2, INTERVAL, DIFFERENCE, REDUCED_DIFFERENCE
  }

  private final Mode mMode;
  private final CollatzBinaryExpansion mOrbit = new CollatzBinaryExpansion(Z.valueOf(27));

  CollatzExpansion27(final Mode mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    final Z result;
    switch (mMode) {
      case REDUCED:
        result = mOrbit.odd();
        break;
      case VALUATION:
        result = mOrbit.valuation();
        break;
      case LOG2:
        result = mOrbit.log2();
        break;
      case INTERVAL:
        return mOrbit.intervalAndAdvance();
      case DIFFERENCE:
        result = mOrbit.difference();
        break;
      case REDUCED_DIFFERENCE:
        final Z odd = mOrbit.odd();
        result = odd.subtract(CollatzBinaryExpansion.stern(odd.bitLength()));
        break;
      default:
        result = mOrbit.value();
        break;
    }
    mOrbit.advance();
    return result;
  }
}
