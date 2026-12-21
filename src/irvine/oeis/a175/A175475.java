package irvine.oeis.a175;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A175475 Decimal expansion of the Dickman function evaluated at 1/3.
 * @author Gregory Morse
 */
public class A175475 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A175475() {
    super(0, CR.ONE
      .subtract(CR.THREE.log())
      .add(CR.THREE.log().square().divide(2))
      .subtract(CR.PI.square().divide(12))
      .add(CrFunctions.POLYLOG.cr(2, CR.ONE_THIRD)));
  }
}
