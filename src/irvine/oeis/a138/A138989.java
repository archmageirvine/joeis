package irvine.oeis.a138;

import irvine.math.z.Frobenius;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A138989 a(n) = Frobenius number for 3 successive primes = F[p(n), p(n+1), p(n+2)].
 * @author Gregory Morse
 */
public class A138989 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final Z[] mWindow;

  protected A138989(final int width) {
    mWindow = new Z[width];
    for (int k = 1; k < width; ++k) {
      mWindow[k] = mPrimes.next();
    }
  }

  /** Construct the sequence. */
  public A138989() {
    this(3);
  }

  @Override
  public Z next() {
    System.arraycopy(mWindow, 1, mWindow, 0, mWindow.length - 1);
    mWindow[mWindow.length - 1] = mPrimes.next();
    return Frobenius.frobenius(mWindow);
  }
}
