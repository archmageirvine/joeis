package irvine.oeis.a199;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A199500 Reciprocal of (Imaginary part of first zeta zero divided by 2*Pi).
 * @author Gregory Morse
 */
public class A199500 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A199500() {
    super(0, CR.PI.multiply(2).divide(new ZetaZero(1)));
  }
}
