package irvine.oeis.a271;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271452 Decimal expansion of Hoffman's approximation to Pi.
 * @author Gregory Morse
 */
public class A271452 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271452() {
    super(1, CR.TEN.pow(105).divide(1122211122).pow(new Q(1, 193)));
  }
}
