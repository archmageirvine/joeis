package irvine.oeis.a393;

import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A393621 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1) * x*A(x) ) / A(x)^(n+1) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A393621 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A393621() {
    super(n -> n.multiply(n.add(1)), n -> n.add(1), 1, false, 1);
  }
}
