package irvine.oeis.a344;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A344985 Sum of imbalance of all initial subsequences of the binary representation of n.
 * @author Gregory Morse
 */
public class A344985 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A344985() {
    super(1, new long[] {1}, (n, a) -> a.apply(n / 2)
            .add(Math.abs(2 * Long.bitCount(n) - Long.SIZE + Long.numberOfLeadingZeros(n))));
  }
}
