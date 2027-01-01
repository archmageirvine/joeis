package irvine.oeis.a293;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A293383 Decimal expansion of Sum_{n&gt;=1} (2^(n+1) - 3)^n / (n * 3^n * 2^(n^2)).
 * @author Gregory Morse
 */
public class A293383 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A293383() {
    super(0, RapidRealSum.sum(1, false, k -> CR.TWO.subtract(CR.THREE.shiftRight(2 * k)).divide(3).pow(2L * k).divide(2L * k)
      .add(CR.TWO.subtract(CR.THREE.shiftRight(2 * k - 1)).divide(3).pow(2L * k - 1).divide(2L * k - 1))));
  }
}
