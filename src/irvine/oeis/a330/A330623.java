package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.oeis.a317.A317805;

/**
 * A330623 Lexicographically earliest sequence of positive terms such that for any n &gt; 0 and k &gt; 0, a(n+2*k) &lt;&gt; gcd(a(n), a(n+k)).
 * @author Gregory Morse
 */
public class A330623 extends A317805 {

  /** Construct the sequence. */
  public A330623() {
    super(1, Functions.GCD::i);
  }
}
