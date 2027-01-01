package irvine.oeis.a306;

import irvine.oeis.a317.A317805;

/**
 * A306696 Lexicographically earliest sequence of nonnegative terms such that for any n &gt; 0 and k &gt; 0, if a(n) &gt;= a(n+k), then a(n+2*k) &lt;&gt; a(n+k).
 * @author Gregory Morse
 */
public class A306696 extends A317805 {

  /** Construct the sequence. */
  public A306696() {
    super(0, (a, b) -> a >= b ? b : -1);
  }
}
