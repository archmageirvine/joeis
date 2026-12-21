package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.math.cr.functions.CrFunctions;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A246849 Decimal expansion of 1-delta_0, where delta_0 is the Hall-Montgomery constant (A143301).
 * @author Gregory Morse
 */
public class A246849 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A246849() {
    super(0, CR.PI.square().divide(6)
      .add(CR.HALF.exp()
        .add(1).log())
      .subtract(CR.HALF.exp()
        .add(1).log().square())
      .subtract(CrFunctions.POLYLOG.cr(2, CR.HALF.exp()
          .add(1).inverse()).multiply(2)));
  }
}
