package irvine.oeis.a275;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A275976 Decimal expansion of a constant relating to the density of Fibonacci integers.
 * @author Gregory Morse
 */
public class A275976 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A275976() {
    super(1, Zeta.zeta(2).multiply(2).multiply(Zeta.zeta(3).divide(Zeta.zeta(6)).divide(CR.PHI.log()).sqrt()));
  }
}
