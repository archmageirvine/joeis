package irvine.oeis.a385;

import irvine.math.cr.CR;
import irvine.oeis.a306.A306243;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A385686 Decimal expansion of exp((Sum_{k&gt;=2} log(k)/k!)/(e-1)).
 * @author Gregory Morse
 */
public class A385686 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A385686() {
    super(1, new A306243().getCR().divide(CR.E.subtract(1)).exp());
  }
}
