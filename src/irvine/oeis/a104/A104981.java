package irvine.oeis.a104;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;

/**
 * A104981 Column 1 of triangle A104980; also equals column 0 of triangle A104986, which equals the matrix logarithm of A104980.
 * @author Gregory Morse
 */
public class A104981 extends Sequence0 {

  private final A104984 mInverse = new A104984();
  private final List<Z> mValues = new ArrayList<>();
  private final Sequence mSource;
  private final int mSkip;

  protected A104981(final Sequence source, final int skip) {
    mSource = source;
    mSkip = skip;
  }

  /** Construct the sequence. */
  public A104981() {
    this(new LambdaSequence(0, n -> n == 1 ? Z.ONE : Z.ZERO), 0);
  }

  @Override
  public Z next() {
    // Solve A104984 * v = source by forward substitution. The first
    // mSkip entries of both vectors are zero and are omitted.
    final int n = mValues.size() + mSkip;
    Z v = mSource.next();
    for (int k = mSkip; k < n; ++k) {
      v = v.subtract(mInverse.compute(n, k).multiply(mValues.get(k - mSkip)));
    }
    mValues.add(v);
    return v;
  }
}
