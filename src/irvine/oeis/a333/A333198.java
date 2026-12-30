package irvine.oeis.a333;

import irvine.math.cr.CR;
import irvine.oeis.a341.A341908;
import irvine.oeis.a357.A357471;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A333198 Decimal expansion of a constant related to the asymptotics of A306734 and A333179.
 * @author Gregory Morse
 */
public class A333198 extends DecimalExpansionSequence {

  private static CR value() {
    final CR t = new A357471().getCR();
    return CR.ONE.subtract(t).log().square().multiply(4).subtract(CR.PI.square()).divide(3).add(A341908.dilog(t).multiply(4)).sqrt().exp();
  }

  /** Construct the sequence. */
  public A333198() {
    super(1, value());
  }
}
