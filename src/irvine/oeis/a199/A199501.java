package irvine.oeis.a199;

import irvine.math.cr.CR;
import irvine.math.cr.ZetaZero;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A199501 Pi raised to fraction of imaginary part of second and third Riemann zeta function zero.
 * @author Gregory Morse
 */
public class A199501 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A199501() {
    super(1, CR.PI.pow(new ZetaZero(2).divide(new ZetaZero(3))));
  }
}
