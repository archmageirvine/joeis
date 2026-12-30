package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004001;
import irvine.oeis.a188.A188163;

/**
 * A265900 Main diagonal of arrays A265901 and A265903.
 * @author Gregory Morse
 */
public class A265900 extends Sequence1 {

  private final A004001 mH = new A004001();
  private final A188163 mFirst = new A188163();
  private int mSteps;

  /** Construct the sequence. */
  public A265900() {
    this(0);
  }

  protected A265900(final int steps) {
    mSteps = steps;
  }

  // A087686(k+1) is the least x with x - A004001(x) = k.
  // Iterate up to that fixed point instead of caching the entire array.
  private int advance(final int k) {
    int x = k;
    int y;
    while ((y = Math.addExact(k, mH.a(x))) != x) {
      x = y;
    }
    return x;
  }

  @Override
  public Z next() {
    int v = mFirst.next().intValueExact();
    for (int j = 0; j < mSteps; ++j) {
      v = advance(v);
    }
    ++mSteps;
    return Z.valueOf(v);
  }
}
