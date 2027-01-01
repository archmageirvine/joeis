package irvine.oeis.a240;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A240340 Decimal expansion of the constant 'lambda' such that exp(lambda*z) is the first nontrivial first quadrant complex solution of this form to the functional equation f(z+1)-f(z)=f'(z) [real part].
 * @author Gregory Morse
 */
public class A240340 extends DecimalExpansionSequence {

  private static final CR B = new A240341().getCR();

  /** Construct the sequence. */
  public A240340() {
    super(1, B.divide(B.tan()).subtract(CR.ONE));
  }
}
