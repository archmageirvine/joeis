package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.ArmstrongNumbers;

/**
 * A005188 Armstrong (or pluperfect, or Plus Perfect, or narcissistic) numbers: m-digit nonnegative numbers equal to sum of the m-th powers of their digits.
 * @author Sean A. Irvine
 */
public class A005188 extends FiniteSequence {

  private static final class Decimal extends ArmstrongNumbers {
    private Decimal() {
      super(10, false);
    }
  }

  private boolean mFirst = true;

  /** Construct the sequence. */
  public A005188() {
    super(1, FINITE, new Z[0]);
  }

  @Override
  public Z next() {
    if (mFirst) {
      add(Z.ZERO);
      for (final Z n : new Decimal().getInitTerms()) {
        add(n);
      }
      mFirst = false;
    }
    return super.next();
  }
}
