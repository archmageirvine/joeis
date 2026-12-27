package irvine.oeis.a381;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A381473 Decimal expansion of the smallest positive solution to 2*x = tan(x).
 * @author Gregory Morse
 */
public class A381473 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A381473() {
    super(1, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.tan().subtract(x.multiply(2));
      }
    }.inverseMonotone(CR.ONE, CR.THREE.divide(2)).execute(CR.ZERO));
  }
}
