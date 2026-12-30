package irvine.oeis.a131;

import irvine.math.cr.ZetaZero;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A131583 Concatenation of first n numbers of the decimal expansion of imaginary part of first nontrivial zero of Riemann zeta function.
 * @author Gregory Morse
 */
public class A131583 extends Sequence0 {

  private final DecimalExpansionSequence mDigits;
  private Z mPrefix = Z.ZERO;

  protected A131583(final int index) {
    mDigits = new DecimalExpansionSequence(2, new ZetaZero(index));
  }

  /** Construct the sequence. */
  public A131583() {
    this(1);
  }

  @Override
  public Z next() {
    mPrefix = mPrefix.multiply(10).add(mDigits.next());
    return mPrefix;
  }
}
