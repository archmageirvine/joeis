package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a137.A137139;

/**
 * A257534 Numbers n such that the decimal expansions of both n and n^2 have 4 as the digit with the smallest value and 7 as the digit with the largest value.
 * @author Georg Fischer
 */
public class A257534 extends FilterSequence {

  /** Construct the sequence. */
  public A257534() {
    super(1, new A137139(), k -> both(k) && both(k.square()));
  }

  private static boolean both(final Z n) {
    final String s = n.toString();
    return s.indexOf('4') >= 0 && s.indexOf('7') >= 0;
  }
}
