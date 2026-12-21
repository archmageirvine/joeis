package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399222 Decimal expansion of Sum_{k&gt;=1} O(2*k-1)/k^2, where O(k) = A350669(k)/A350670(k) is the k-th odd harmonic number (or harmonic number of the second kind).
 * @author Gregory Morse
 */
public class A399222 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399222() {
    super(1, Zeta.zeta(3).multiply(7).subtract(CR.PI.multiply(2).multiply(new A006752().getCR())));
  }
}
