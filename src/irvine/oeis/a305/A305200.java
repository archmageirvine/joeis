package irvine.oeis.a305;

import irvine.math.cr.CR;
import irvine.oeis.a212.A212480;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A305200 Decimal expansion of the real part of continued exponential of i.
 * @author Gregory Morse
 */
public class A305200 extends DecimalExpansionSequence {

  private static CR component(final CR x, final boolean imaginary) {
    final CR b = A212480.angle(x);
    final CR re = b.divide(x);
    return imaginary ? re.multiply(b.tan()) : re;
  }

  protected A305200(final CR x, final boolean imaginary) {
    super(0, component(x, imaginary));
  }

  /** Construct the sequence. */
  public A305200() {
    this(CR.ONE, false);
  }
}
