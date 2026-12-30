package irvine.oeis.a308;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A308057 Lexicographically earliest sequence of positive terms such that for any distinct m and n, a(m) + 2*a(m+1) &lt;&gt; a(n) + 2*a(n+1).
 * @author Gregory Morse
 */
public class A308057 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private final BinaryOperator<Z> mOp;
  private Z mPrev = null;

  protected A308057(final BinaryOperator<Z> op) {
    mOp = op;
  }

  /** Construct the sequence. */
  public A308057() {
    this((x, y) -> x.add(y.multiply2()));
  }

  @Override
  public Z next() {
    Z t = Z.ONE;
    if (mPrev != null) {
      while (!mSeen.add(mOp.apply(mPrev, t))) {
        t = t.add(1);
      }
    }
    mPrev = t;
    return t;
  }
}
