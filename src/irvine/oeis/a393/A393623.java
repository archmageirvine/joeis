package irvine.oeis.a393;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A393623 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1) * x*A(x)^3 ) / A(x)^(n+1) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A393623 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A393623() {
    super(n -> n.multiply(n.add(1)), n -> n.add(1), 3, false, 1);
  }
}
