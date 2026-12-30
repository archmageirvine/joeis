package irvine.oeis.a196;

import irvine.math.cr.CR;
import irvine.math.cr.UnaryCrFunction;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A196996 Decimal expansion of xo, where P=(xo,yo) is the point with xo &gt; 0 nearest O=(0,0) at which a line y=m*x meets the curve y=sin(3x) orthogonally.
 * @author Gregory Morse
 */
public class A196996 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A196996() {
    this(0, 6, 9);
  }

  /**
   * Nearest nonzero normal from the origin to y = sin(kx/2).
   * @param offset first index
   * @param k twice the frequency
   * @param lo lower endpoint in tenths
   */
  protected A196996(final int offset, final int k, final int lo) {
    super(offset, new UnaryCrFunction() {
      @Override
      public CR execute(final CR x) {
        return x.multiply(4).add(x.multiply(k).sin().multiply(k));
      }
    }.inverseMonotone(CR.valueOf(lo).divide(10), CR.valueOf(lo + 1).divide(10)).execute(CR.ZERO));
  }
}
