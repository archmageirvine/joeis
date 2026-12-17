package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A393763 O.g.f. A(x) satisfies: [x^n] exp( n^2*(n+3)*x - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393763 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A393763() {
    super(n -> n, (n, k) -> k == 1 ? n.square().multiply(n.add(3)) : Z.ZERO);
  }
}
