package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A246856 Decimal expansion of 'alpha', the threshold angle associated with the best constant in [a variation of] Hardy's inequality for a domain defined as a non-convex plane sector of angle alpha.
 * @author Gregory Morse
 */
public class A246856 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A246856() {
    super(1, CR.PI
      .add(ComputableReals.SINGLETON.atan(CrFunctions.GAMMA.cr(CR.THREE.divide(4)).square().multiply(4).divide(CrFunctions.GAMMA.cr(CR.ONE.divide(4)).square())).multiply(4)));
  }
}
