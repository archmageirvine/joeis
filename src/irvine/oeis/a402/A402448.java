package irvine.oeis.a402;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A402448 Decimal expansion of Pi*sqrt(10).
 * @author Sean A. Irvine
 */
public class A402448 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A402448() {
    super(1, CR.PI.multiply(CR.TEN.sqrt()));
  }
}
