package irvine.oeis.cons;

import java.util.function.UnaryOperator;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;

/**
 * Decimal expansion of a zero of a continuous strictly monotone function.
 * @author Gregory Morse
 */
public class MonotoneRootSequence extends DecimalExpansionSequence {

  /**
   * Construct the sequence.
   * @param offset first digit index
   * @param low lower bound for the root
   * @param high upper bound for the root
   * @param function function whose values at the endpoints have opposite signs
   */
  protected MonotoneRootSequence(final int offset, final CR low, final CR high, final UnaryOperator<CR> function) {
    super(offset, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return function.apply(x);
      }
    }.inverseMonotone(low, high).execute(CR.ZERO));
  }
}
