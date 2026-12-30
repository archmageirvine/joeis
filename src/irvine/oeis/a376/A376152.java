package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.a192.A192918;
import irvine.oeis.a341.A341908;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376152 Decimal expansion of a constant related to the asymptotics of A376530.
 * @author Gregory Morse
 */
public class A376152 extends DecimalExpansionSequence {

  private static CR value() {
    final CR r = new A192918().getCR();
    return r.log().square().add(A341908.dilog(CR.ONE.subtract(r)).multiply(2))
      .subtract(A341908.dilog(CR.ONE.subtract(r.pow(3))).multiply(2).divide(3)).sqrt().multiply(2).exp();
  }

  /** Construct the sequence. */
  public A376152() {
    super(1, value());
  }
}
