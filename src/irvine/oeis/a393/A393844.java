package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A393844 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1)*(n+2)*(n+3)*x - 24*n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393844 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A393844() {
    super(n -> n.multiply(24), (n, k) -> k == 1 ? n.multiply(n.add(1)).multiply(n.add(2)).multiply(n.add(3)) : Z.ZERO);
  }
}
