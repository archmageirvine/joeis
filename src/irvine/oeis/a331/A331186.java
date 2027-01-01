package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a067.A067004;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331186 Exponent of the highest power of prime(A067004(n)) which divides n, where A067004 is the ordinal transform of number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A331186 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331186() {
    super(1, new A067004(), (n, k) -> Functions.VALUATION.z(Z.valueOf(n), Functions.PRIME.z(k)));
  }
}
