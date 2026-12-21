package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193015 Decimal expansion of the constant term of the reduction of sinh(x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193015 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193015() {
    super(0, CR.FIVE.sqrt().divide(2).cosh().multiply(CR.HALF.sinh())
      .subtract(CR.FIVE.sqrt().divide(2).sinh().multiply(CR.HALF.cosh()).divide(CR.FIVE.sqrt())));
  }
}
