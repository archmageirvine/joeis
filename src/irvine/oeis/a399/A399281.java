package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399281 Decimal expansion of Sum_{k&gt;=1} H(4*k-2)/(2*k-1)^2, where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A399281 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399281() {
    super(1, CR.PI.multiply(new A006752().getCR()).divide(2).add(Zeta.zeta(3).multiply(21).divide(32)));
  }
}
