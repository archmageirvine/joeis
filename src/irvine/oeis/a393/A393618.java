package irvine.oeis.a393;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A393618 O.g.f. A(x) satisfies: [x^n] exp( n*(n-1)*x ) / A(x)^(n-1) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A393618 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A393618() {
    super(n -> n.multiply(n.subtract(1)), n -> n.subtract(1), 0, false, 1);
  }
}
