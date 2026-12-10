package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A402939 Numbers k such that reversing the binary digits of 3k+1 gives k.
 * @author Sean A. Irvine
 */
public class A402939 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A402939() {
    super(1, k -> Functions.REVERSE.l(2, 3 * k + 1) == k);
  }
}
