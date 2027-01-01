package irvine.oeis.a403;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A403846 a(n) = Tr((2^(1/5) - 1)^(-n))/5, where Tr is the field trace from Q(2^(1/5)) to Q.
 * @author Gregory Morse
 */
public class A403846 extends LinearRecurrence {

  /** Construct the sequence. */
  public A403846() {
    super(0, new long[] {1, 5, 10, 10, 5}, new long[] {1, 1, 9, 61, 409});
  }
}
