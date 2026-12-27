package irvine.oeis.a363;

import irvine.math.cr.CR;
import irvine.oeis.a306.A306243;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A363767 Decimal expansion of 2^(e-2)*e^Sum_{k=2..oo} log(k)/k!.
 * @author Gregory Morse
 */
public class A363767 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A363767() {
    super(1, CR.TWO.pow(CR.E.subtract(2)).multiply(new A306243().getCR().exp()));
  }
}
