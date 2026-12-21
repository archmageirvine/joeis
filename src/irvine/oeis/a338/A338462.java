package irvine.oeis.a338;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A338462 Decimal expansion of the constant Pi(5,4).
 * @author Gregory Morse
 */
public class A338462 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A338462() {
    super(1, CR.FIVE.sqrt().multiply(CR.PI.square()).divide(CR.ONE.add(CR.FIVE.sqrt()).divide(2).log().multiply(25)));
  }
}
