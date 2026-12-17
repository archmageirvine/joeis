package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A392214 G.f. A(x) satisfies [x^n] A(x)^prime(n) = prime(n)^n for n &gt;= 1.
 * @author Gregory Morse
 */
public class A392214 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A392214() {
    super(false, 1, n -> Functions.PRIME.z(n), n -> Functions.PRIME.z(n).pow(n), n -> Z.ZERO);
  }
}
