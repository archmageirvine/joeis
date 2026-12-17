package irvine.oeis.a033;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A033498 a(n) = a(n-1)+ a(round(2*(n-1)/3)) +a(round((n-1)/3)) starting a(1)=1.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A033498 extends CachedSequence {

  private final int mSecond;
  private int mNext = 1;

  protected A033498(final int second) {
    super(1);
    mSecond = second;
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    while (mNext < n) {
      a(mNext);
    }
    mNext = n + 1;
    if (n <= 2) {
      return n == 1 ? Z.ONE : Z.valueOf(mSecond);
    }
    return a(n - 1).add(a((2L * n - 1) / 3)).add(a(n / 3));
  }

  /** Construct the sequence. */
  public A033498() {
    this(3);
  }
}
