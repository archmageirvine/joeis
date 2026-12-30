package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.a341.A341908;
import irvine.oeis.a356.A356032;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376658 Decimal expansion of a constant related to the asymptotics of A376624 and A376625.
 * @author Gregory Morse
 */
public class A376658 extends DecimalExpansionSequence {

  private static CR value() {
    final CR r = new A356032().getCR();
    return r.log().square().multiply(2).add(A341908.dilog(r)).sqrt().multiply(2).exp();
  }

  /** Construct the sequence. */
  public A376658() {
    super(1, value());
  }
}
