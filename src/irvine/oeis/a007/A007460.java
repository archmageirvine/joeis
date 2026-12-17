package irvine.oeis.a007;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;

/**
 * A007460 Shifts left under OR-convolution with itself.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A007460 extends AbstractSequence implements DirectSequence {

  private final List<Z> mTerms = new ArrayList<>();
  private final BinaryOperator<Z> mOp;
  private int mN = -1;

  protected A007460(final Z first, final BinaryOperator<Z> op) {
    super(0);
    mTerms.add(first);
    mTerms.add(Z.ONE);
    mOp = op;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    while (mTerms.size() <= index) {
      final int last = mTerms.size() - 1;
      Z sum = Z.ZERO;
      for (int k = 0; k < last - k; ++k) {
        sum = sum.add(mOp.apply(mTerms.get(k), mTerms.get(last - k)));
      }
      sum = sum.multiply2();
      if ((last & 1) == 0) {
        final Z mid = mTerms.get(last / 2);
        sum = sum.add(mOp.apply(mid, mid));
      }
      mTerms.add(sum);
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }

  /** Construct the sequence. */
  public A007460() {
    this(Z.ONE, Z::or);
  }
}
