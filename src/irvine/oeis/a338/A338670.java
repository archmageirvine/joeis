package irvine.oeis.a338;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A338670 Decimal expansion of the sum of the negative and positive local extreme values of the sinc function for x &gt; 0 (negated).
 * @author Gregory Morse
 */
public class A338670 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A338670() {
    super(0, CR.THREE.subtract(CR.E).divide(2));
  }
}
