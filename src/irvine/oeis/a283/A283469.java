package irvine.oeis.a283;

import java.util.function.IntBinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004001;

/**
 * A283469 a(n) = A004001(A004001(n-1)) OR A004001(n-A004001(n-1)), a(1) = a(2) = 1.
 * @author Gregory Morse
 */
public class A283469 extends Sequence1 {

  private final A004001 mH = new A004001();
  private final int mInitial;
  private final IntBinaryOperator mOp;
  private int mN = 0;

  protected A283469(final int initial, final IntBinaryOperator op) {
    mInitial = initial;
    mOp = op;
  }

  /** Construct the sequence. */
  public A283469() {
    this(1, (x, y) -> x | y);
  }

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.valueOf(mInitial);
    }
    final int k = mH.a(mN - 1);
    return Z.valueOf(mOp.applyAsInt(mH.a(k), mH.a(mN - k)));
  }
}
