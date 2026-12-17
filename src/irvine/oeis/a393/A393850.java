package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A393850 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = n*(n+1) * [x^(n-1)] A(x)^(n+1) for n &gt;= 1 with A'(0) = 1.
 * @author Gregory Morse
 */
public class A393850 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A393850() {
    super(false, 1, n -> n.add(1), n -> Z.ZERO, n -> n.multiply(n.add(1)));
  }
}
