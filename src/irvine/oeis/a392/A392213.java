package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A392213 G.f. A(x) satisfies [x^n] A(x)^prime(n) = prime(n) * n^n for n &gt;= 1.
 * @author Gregory Morse
 */
public class A392213 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A392213() {
    super(false, 1, n -> Functions.PRIME.z(n), n -> Functions.PRIME.z(n).multiply(n.pow(n)), n -> Z.ZERO);
  }
}
