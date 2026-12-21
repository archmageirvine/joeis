package irvine.oeis.a399;

import irvine.math.cr.CR;
import irvine.math.cr.Zeta;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399484 Decimal expansion of Sum_{k&gt;=1} (-1)^(k+1) * H(2*k)^2/(2*k), where H(k) = A001008(k)/A002805(k) is the k-th harmonic number.
 * @author Gregory Morse
 */
public class A399484 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399484() {
    super(0, Zeta.zeta(3).multiply(3).divide(32)
      .subtract(CR.PI.square().multiply(CR.LOG2).divide(24))
      .add(CR.LOG2.pow(3).divide(24))
      .add(CR.PI.multiply(new A006752().getCR()).divide(4)));
  }
}
