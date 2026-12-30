package irvine.oeis.a244;

import irvine.math.cr.CR;
import irvine.oeis.a096.A096418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A244996 Decimal expansion of the moment derivative W_3'(0) associated with the radial probability distribution of a 3-step uniform random walk.
 * @author Gregory Morse
 */
public class A244996 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A244996() {
    super(0, A096418.clausen(CR.PI.divide(3)).divide(CR.PI));
  }
}
