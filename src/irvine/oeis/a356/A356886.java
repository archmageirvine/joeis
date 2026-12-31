package irvine.oeis.a356;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A356886 Write n as 2^m - k, where 2^m is the least power of 2 such that 2^m &gt;= n, and k is a number in the range 0 &lt;= k &lt; 2^(m-1) - 1. Then for n such that k=0, a(n)=n, and for n such that k &gt; 0, a(n) is the smallest odd prime multiple of a(k) that is not already a term.
 * @author Gregory Morse
 */
public class A356886 extends LeastUnusedMultipleSequence {

  private final List<Z> mTerms = new ArrayList<>();

  /** Construct the sequence. */
  public A356886() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mTerms.add(j);
    final int n = mTerms.size() + 1;
    if (Integer.bitCount(n) == 1) {
      return Z.valueOf(n);
    }
    final Z d = mTerms.get(2 * Integer.highestOneBit(n) - n - 1);
    long p = 3;
    while (used(d.multiply(p))) {
      p = Functions.NEXT_PRIME.l(p);
    }
    return d.multiply(p);
  }
}
