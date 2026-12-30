package irvine.oeis.a199;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A199499 Imaginary part of first zeta zero divided by 2*Pi.
 * @author Gregory Morse
 */
public class A199499 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A199499() {
    super(1, new ZetaZero(1).divide(CR.PI.multiply(2)));
  }
}
