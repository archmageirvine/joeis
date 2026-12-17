package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A393174 O.g.f. A(x) satisfies: [x^n] exp( n^2*(n-1)*x - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393174 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A393174() {
    super(n -> n, (n, k) -> k == 1 ? n.square().multiply(n.subtract(1)) : Z.ZERO);
    setOffset(2);
    super.next();
  }
}
