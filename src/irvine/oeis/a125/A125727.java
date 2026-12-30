package irvine.oeis.a125;

import irvine.oeis.recur.RecamanWalk;

/**
 * A125727 a(1)=1. a(2)=2. a(n) = the smallest positive integer not occurring earlier in the sequence such that a(n-2)+a(n-1) is congruent to a(n) (mod n).
 * @author Gregory Morse
 */
public class A125727 extends RecamanWalk {

  private long mPrevious = 0;

  /** Construct the sequence. */
  public A125727() {
    super(1, 1);
  }

  @Override
  protected long step(final long n, final long x) {
    final long sum = mPrevious + x;
    mPrevious = x;
    long t = sum % n;
    while (!available(t)) {
      t += n;
    }
    return n == 2 ? 2 : t;
  }
}
