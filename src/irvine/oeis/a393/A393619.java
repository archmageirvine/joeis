package irvine.oeis.a393;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A393619 O.g.f. A(x) satisfies: [x^n] exp( n*(n-1)*x*A(x) ) / A(x)^(n-1) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A393619 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A393619() {
    super(n -> n.multiply(n.subtract(1)), n -> n.subtract(1), 1, false, 1);
  }
}
