package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A270778 Primes p such that sigma(p-1) - phi(p-1) = (3p-5)/2.
 * @author Gregory Morse
 */
public class A270778 extends FilterSequence {

  /** Construct the sequence. */
  public A270778() {
    super(1, new A000040(), p -> {
      final Z m = p.subtract(1);
      return Functions.SIGMA1.z(m).subtract(Functions.PHI.z(m)).multiply2().equals(p.multiply(3).subtract(5));
    });
  }
}
