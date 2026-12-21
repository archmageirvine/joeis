package irvine.oeis.a147;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A147776 Decimal expansion of z^(-3)+z^(-2)+z^(-1)+1+z+z^2+z^3, where z = exp(2*Pi*I/23).
 * @author Gregory Morse
 */
public class A147776 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A147776() {
    super(1, CR.SEVEN
      .subtract(CR.PI.divide(23).sin().square().multiply(56))
      .add(CR.PI.divide(23).sin().pow(4).multiply(112))
      .subtract(CR.PI.divide(23).sin().pow(6).multiply(64)));
  }
}
