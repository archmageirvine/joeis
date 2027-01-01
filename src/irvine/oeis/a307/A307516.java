package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A307516 Numbers whose maximum prime index and minimum prime index differ by more than 1.
 * @author Gregory Morse
 */
public class A307516 extends FilterSequence {

  /** Construct the sequence. */
  public A307516() {
    super(1, new A000027().skip(1), k -> Functions.PRIME_PI.z(Functions.GPF.z(k)).subtract(Functions.PRIME_PI.z(Functions.LPF.z(k))).compareTo(Z.ONE) > 0);
  }
}
