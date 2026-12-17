package irvine.oeis.a393;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A393866 G.f. A(x) satisfies [x^n] A(x)^prime(n) = prime(n) * [x^(n-1)] A(x)^prime(n) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A393866 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A393866() {
    super(false, 1, n -> Functions.PRIME.z(n), n -> Z.ZERO, n -> Functions.PRIME.z(n));
  }
}
