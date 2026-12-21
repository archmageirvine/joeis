package irvine.oeis.a220;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A220001 Benes network size for permutations of n.
 * @author Gregory Morse
 */
public class A220001 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A220001() {
    super(1, new long[] {0, 1}, (n, a) -> a.apply(n / 2).add(a.apply((n + 1) / 2)).add(2 * (n / 2)));
  }
}
