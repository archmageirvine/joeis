package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.a192.A192918;
import irvine.oeis.a341.A341908;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376841 Decimal expansion of a constant related to the asymptotics of A066447 and A333374.
 * @author Gregory Morse
 */
public class A376841 extends DecimalExpansionSequence {

  private static CR value() {
    final CR r = new A192918().getCR();
    return r.log().square().add(A341908.dilog(r.square())).subtract(A341908.dilog(r.square().negate())).sqrt().multiply(2).exp();
  }

  /** Construct the sequence. */
  public A376841() {
    super(1, value());
  }
}
