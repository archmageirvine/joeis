package irvine.oeis.a332;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A332629 Decimal expansion of arclength between (0,1) and (1,e) on y = e^x.
 * @author Gregory Morse
 */
public class A332629 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A332629() {
    this(CR.ONE);
  }

  /**
   * Arc length of exp(kx) from 0 to 1.
   * @param k nonzero exponent multiplier
   */
  protected A332629(final CR k) {
    super(1, primitive(k.abs().multiply(k.exp())).subtract(primitive(k.abs())).divide(k));
  }

  private static CR primitive(final CR t) {
    final CR h = t.square().add(1).sqrt();
    return h.add(t.divide(h.add(1)).log());
  }
}
