package irvine.oeis.a147;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A147777 Decimal expansion of 4+2k, where k = z^(-3)+z^(-2)+z^(-1)+1+z+z^2+z^3 and z = exp(2*Pi*I/23).
 * @author Gregory Morse
 */
public class A147777 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A147777() {
    super(2, CR.TAU.divide(23).cos().add(CR.TAU.multiply(2).divide(23).cos()).add(CR.TAU.multiply(3).divide(23).cos()).multiply(4).add(6));
  }
}
