package irvine.oeis.a240;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A240341 Decimal expansion of the constant 'lambda' such that exp(lambda*z) is the first nontrivial first quadrant complex solution of this form to the functional equation f(z+1)-f(z)=f'(z) [imaginary part].
 * @author Gregory Morse
 */
public class A240341 extends MonotoneRootSequence {

  protected A240341(final int offset, final CR lo, final CR hi, final CR shift) {
    // At z = a + ib with exp(z - shift) = +/-z, a = b cot(b).
    super(offset, lo, hi, b -> b.divide(b.tan()).subtract(b.divide(b.sin()).abs().log()).subtract(shift));
  }

  /** Construct the sequence. */
  public A240341() {
    this(1, CR.SEVEN, CR.EIGHT, CR.ONE);
  }
}
