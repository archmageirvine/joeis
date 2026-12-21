package irvine.oeis.a141;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A141538 Decimal expansion of constant arising in enumerating 2 X 2 integer matrices having a prescribed integer eigenvalue.
 * @author Gregory Morse
 */
public class A141538 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A141538() {
    super(0, CR.SQRT2.multiply(7).add(4).add(CR.ONE.add(CR.SQRT2).log().multiply(3)).divide(CR.PI.square().multiply(3)));
  }
}
