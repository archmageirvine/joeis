package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a018.A018252;

/**
 * A244466 Nonprimes n such that mu(phi(n)) = 1.
 * @author Gregory Morse
 */
public class A244466 extends FilterSequence {

  /** Construct the sequence. */
  public A244466() {
    super(1, new A018252(), n -> Functions.MOBIUS.i(Functions.PHI.z(n)) == 1);
  }
}
