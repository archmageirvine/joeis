package irvine.oeis.a330;

import irvine.oeis.a317.A317805;

/**
 * A330267 Lexicographically earliest sequence of nonnegative terms such that for any n &gt; 0 and k &gt; 0, a(n+2*k) &lt;&gt; max(a(n), a(n+k)).
 * @author Gregory Morse
 */
public class A330267 extends A317805 {

  /** Construct the sequence. */
  public A330267() {
    super(0, Math::max);
  }
}
