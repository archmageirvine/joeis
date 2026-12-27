package irvine.oeis.a382;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidRealSum;

/**
 * A382095 Decimal expansion of exp((Sum_{k&gt;=2} log(k)/(k-1)!)/e).
 * @author Gregory Morse
 */
public class A382095 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A382095() {
    super(1, RapidRealSum.sum(1, true, k -> CR.valueOf(k + 1).log().divide(Functions.FACTORIAL.z(k))).divide(CR.E).exp());
  }
}
