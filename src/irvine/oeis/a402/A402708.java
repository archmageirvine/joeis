package irvine.oeis.a402;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A402708 a(n) = 4*a(n-1) + 3*a(n-2) - 2*a(n-3) for n &gt;= 3, starting with a(0) = 1, a(1) = 1, and a(2) = 7.
 * @author Gregory Morse
 */
public class A402708 extends LinearRecurrence {

  /** Construct the sequence. */
  public A402708() {
    super(0, new long[] {-2, 3, 4}, new long[] {1, 1, 7});
  }
}
