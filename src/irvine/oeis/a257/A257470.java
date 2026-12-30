package irvine.oeis.a257;

import irvine.oeis.recur.MexSequence;

/**
 * A257470 a(n+1) = least number not occurring earlier such that max{a(n), a(n+1)} &gt;= 2 min{a(n), a(n+1)}; a(0) = 0.
 * @author Gregory Morse
 */
public class A257470 extends MexSequence {

  /** Construct the sequence. */
  public A257470() {
    super(0, (s, n) -> s.mex(k -> k.compareTo(s.previous().multiply2()) >= 0 || s.previous().compareTo(k.multiply2()) >= 0), "0");
  }
}
