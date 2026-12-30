package irvine.oeis.a226;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A226571 Decimal expansion of lim_{k-&gt;oo} f(k), where f(1)=2, and f(k) = 2 - log(f(k-1)) for k&gt;1.
 * @author Gregory Morse
 */
public class A226571 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A226571() {
    super(1, LambertW.principal(CR.E.square()));
  }
}
