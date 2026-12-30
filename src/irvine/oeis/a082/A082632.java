package irvine.oeis.a082;

import irvine.math.cr.StieltjesGamma;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A082632 Decimal expansion of lim_{y-&gt;infinity} y^2*(Re(zeta(1 + i/y)) - gamma).
 * @author Gregory Morse
 */
public class A082632 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A082632() {
    super(0, new StieltjesGamma(2).negate().divide(2));
  }
}
