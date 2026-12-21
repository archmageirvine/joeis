package irvine.oeis.a136;

import irvine.math.cr.CR;
import irvine.math.cr.ComputableReals;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A136130 Decimal expansion of the expected value of the spectral radius of a 2 X 2 matrix, whose entries are independent random variables, uniformly distributed over [0,1].
 * @author Gregory Morse
 */
public class A136130 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A136130() {
    super(0, CR.valueOf(3229)
      .subtract(CR.FIVE.sqrt().multiply(215))
      .add(ComputableReals.SINGLETON.asinh(CR.HALF).multiply(1740)).divide(3600));
  }
}
