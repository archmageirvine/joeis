package irvine.oeis.a123;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A123535 Recurrence from values at floor of a third and two-thirds.
 * @author Gregory Morse
 */
public class A123535 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A123535() {
    super(0, new long[] {1}, (n, a) -> a.apply(n / 3).add(a.apply(2 * n / 3)).add(n + 1));
  }
}
