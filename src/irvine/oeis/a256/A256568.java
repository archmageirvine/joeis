package irvine.oeis.a256;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A256568 Decimal expansion of Integral_{0..Pi/2} x^2*log(cos(x))^2 dx, one of the log-cosine integrals related to zeta(3).
 * @author Gregory Morse
 */
public class A256568 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A256568() {
    super(1, CR.PI.divide(1440).multiply(CR.PI.pow(4).multiply(11)
        .add(CR.PI.square().multiply(60).multiply(CR.LOG2.square()))
        .add(CR.LOG2.multiply(720).multiply(Zeta.zeta(3)))));
  }
}
