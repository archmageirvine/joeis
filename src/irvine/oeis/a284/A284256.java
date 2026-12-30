package irvine.oeis.a284;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284256 a(n) = number of prime factors of n that are &gt; the square of smallest prime factor of n (counted with multiplicity), a(1) = 0.
 * @author Gregory Morse
 */
public class A284256 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284256() {
    super(1, new A284255(), (n, t) -> Functions.BIG_OMEGA.z(Z.valueOf(n).divide(t)));
  }
}
