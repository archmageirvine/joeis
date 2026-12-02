package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.a039.A039701;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A341765 Consider gaps between successive odd primes from 3 up to prime(n+2). Let k1 be number of gaps congruent to 2 (mod 6) and let k2 be number of gaps congruent to 4 (mod 6). Then a(n) = k1 - k2.
 * @author Gregory Morse
 */
public class A341765 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A341765() {
    super(1, new A039701().skip(2), v -> Z.valueOf(3).subtract(v));
  }
}
