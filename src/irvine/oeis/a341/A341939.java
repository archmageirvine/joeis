package irvine.oeis.a341;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A341939 Numbers m such that phi(m)/tau(m) is a square of an integer where phi is the Euler totient function (A000010) and tau is the number of divisors function (A000005).
 * @author Gregory Morse
 */
public class A341939 extends FilterSequence {

  /** Construct the sequence. */
  public A341939() {
    super(1, new A000027(), k -> {
      final Z[] qr = Functions.PHI.z(k).divideAndRemainder(Functions.TAU.z(k));
      return qr[1].isZero() && qr[0].isSquare();
    });
  }
}
