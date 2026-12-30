package irvine.oeis.a127;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A127915 a(1)=1, a(2)=2. For n &gt;= 3, a(n) is the smallest positive integer not occurring earlier in the sequence such that floor(a(n)/a(n-1)) does not equal floor(a(n-1)/a(n-2)).
 * @author Gregory Morse
 */
public class A127915 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A127915() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return k / last != last / older;
  }
}
