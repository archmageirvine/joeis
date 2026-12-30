package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A191768 G.f. a(x) satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^A000265(n) where A000265(n) = largest odd divisor of n.
 * @author Gregory Morse
 */
public class A191768 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A191768() {
    super((k, s) -> RING.pow(s, Functions.MAKE_ODD.z(k)));
  }
}
