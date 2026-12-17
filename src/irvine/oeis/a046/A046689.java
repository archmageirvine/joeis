package irvine.oeis.a046;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A046689 Primes p such that p+1 divides 24.
 * @author Georg Fischer
 */
public class A046689 extends FiniteSequence {

  /** Construct the sequence. */
  public A046689() {
    super(1, FINITE, new Z[0]);
    for (int p = 2; p < 24; ++p) {
      if (24 % (p + 1) == 0 && Z.valueOf(p).isProbablePrime()) {
        add(Z.valueOf(p));
      }
    }
  }
}
