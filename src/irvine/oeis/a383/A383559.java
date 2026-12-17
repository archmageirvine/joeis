package irvine.oeis.a383;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitExponentialQuotient;

/**
 * A383559 O.g.f. A(x) satisfies: [x^n] exp( n*(2*n+1)*x ) / A(x) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A383559 extends ImplicitExponentialQuotient {

  /** Construct the sequence. */
  public A383559() {
    super(n -> n.multiply(n.multiply2().add(1)), n -> Z.ONE, 0, false, 3);
  }
}
