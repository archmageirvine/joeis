package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.a075.A075778;
import irvine.oeis.a341.A341908;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376659 Decimal expansion of a constant related to the asymptotics of A376626 and A376627.
 * @author Gregory Morse
 */
public class A376659 extends DecimalExpansionSequence {

  private static CR value() {
    final CR r = new A075778().getCR();
    return r.log().square().multiply(6).add(A341908.dilog(CR.ONE.subtract(r.square())).multiply(2)).sqrt().exp();
  }

  /** Construct the sequence. */
  public A376659() {
    super(1, value());
  }
}
