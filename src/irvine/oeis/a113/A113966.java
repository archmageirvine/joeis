package irvine.oeis.a113;

import irvine.oeis.recur.MexSequence;

/**
 * A113966 a(1)=1; for n&gt;1, a(n) is the smallest positive integer not occurring earlier in the sequence such that |a(n)-a(n-1)| does not divide a(n).
 * @author Gregory Morse
 */
public class A113966 extends MexSequence {

  /** Construct the sequence. */
  public A113966() {
    super(1, (s, n) -> s.mex(k -> !k.mod(k.subtract(s.previous()).abs()).isZero()), "1");
  }
}
