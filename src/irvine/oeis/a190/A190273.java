package irvine.oeis.a190;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A190273 Numbers n such that n' = m+1, with n and m semiprimes and gcd(m,n)&gt;1, where n' is the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A190273 extends FilterSequence {

  /** Construct the sequence. */
  public A190273() {
    super(1, new A001358(), n -> {
      final Z m = Functions.ARD.z(n).subtract(1);
      return !n.gcd(m).isOne() && Functions.BIG_OMEGA.l(m) == 2;
    });
  }
}
