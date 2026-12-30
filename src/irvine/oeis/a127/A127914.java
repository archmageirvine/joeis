package irvine.oeis.a127;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A127914 a(1)=1. For n &gt;= 2, a(n) is the smallest positive integer not occurring earlier in the sequence such that floor(a(n)/n) does not equal floor(a(n-1)/(n-1)).
 * @author Gregory Morse
 */
public class A127914 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A127914() {
    super(4);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return k / n != last / (n - 1);
  }
}
