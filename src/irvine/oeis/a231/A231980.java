package irvine.oeis.a231;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A231980 Imaginary part of first nontrivial Riemann zeta zero divided by Pi.
 * @author Gregory Morse
 */
public class A231980 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A231980() {
    super(1, new ZetaZero(1).divide(CR.PI));
  }
}
