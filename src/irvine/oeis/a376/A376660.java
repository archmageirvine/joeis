package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.a088.A088559;
import irvine.oeis.a341.A341908;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376660 Decimal expansion of a constant related to the asymptotics of A376630 and A376631.
 * @author Gregory Morse
 */
public class A376660 extends DecimalExpansionSequence {

  private static CR value() {
    final CR r = new A088559().getCR();
    return r.log().square().multiply(3).divide(4).add(A341908.dilog(r.sqrt()).multiply(2)).subtract(CR.PI.square().divide(6)).sqrt().exp();
  }

  /** Construct the sequence. */
  public A376660() {
    super(1, value());
  }
}
