package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A393843 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1)*(n+2)*x - 6*n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393843 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A393843() {
    super(n -> n.multiply(6), (n, k) -> k == 1 ? n.multiply(n.add(1)).multiply(n.add(2)) : Z.ZERO);
  }
}
