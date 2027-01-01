package irvine.oeis.a067;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A067869 Numbers k such that k and 2^k end with the same 5 digits.
 * @author Sean A. Irvine
 */
public class A067869 extends LinearRecurrence {

  /** Construct the sequence. */
  public A067869() {
    super(1, new long[] {-1, 2}, new long[] {48736, 148736});
  }
}
