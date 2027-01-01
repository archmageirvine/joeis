package irvine.oeis.a330;

import irvine.oeis.a317.A317805;

/**
 * A330629 Lexicographically earliest sequence of nonnegative terms such that for any n &gt; 0 and k &gt; 0, a(n+2*k) &lt;&gt; floor((a(n) + a(n+k))/2).
 * @author Gregory Morse
 */
public class A330629 extends A317805 {

  /** Construct the sequence. */
  public A330629() {
    super(0, (a, b) -> (a + b) >>> 1);
  }
}
