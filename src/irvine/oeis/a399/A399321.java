package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399321 Decimal expansion of Pi*(1 + gamma)/32, where gamma is Euler's constant A001620.
 * @author Sean A. Irvine
 */
public class A399321 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399321() {
    super(0, CR.GAMMA.add(1).multiply(CR.PI).divide(32));
  }
}
