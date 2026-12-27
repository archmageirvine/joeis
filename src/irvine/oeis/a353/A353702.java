package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A353702 Composite k such that tau(k') = (tau(k))', where tau(k) is the number of divisors of k (A000005) and k' is the arithmetic derivative of k (A003415).
 * @author Gregory Morse
 */
public class A353702 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A353702() {
    super(1, 4, n -> !Z.valueOf(n).isPrime() && Functions.TAU.z(Functions.ARD.z(n)).equals(Functions.ARD.z(Functions.TAU.z(n))));
  }
}
