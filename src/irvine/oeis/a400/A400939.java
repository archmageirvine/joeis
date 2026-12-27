package irvine.oeis.a400;

import irvine.oeis.recur.RecamanWalk;

/**
 * A400939 The halving Recaman walk: a(1) = 1; for n &gt; 1, a(n) = a(n-1)/2 if a(n-1) is even and a(n-1)/2 has not already appeared, otherwise a(n) = a(n-1) + n.
 * @author Gregory Morse
 */
public class A400939 extends RecamanWalk {

  /** Construct the sequence. */
  public A400939() {
    super(1, 1);
  }

  @Override
  protected long step(final long n, final long x) {
    return (x & 1) == 0 && available(x / 2) ? x / 2 : x + n;
  }
}
