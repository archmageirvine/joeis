package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A154296 Primes of the form (1+2+3+...+m)/15 = A000217(m)/15, for some m.
 * @author Georg Fischer, Gregory Morse
 */
public class A154296 extends FiniteSequence {

  protected A154296(final int divisor) {
    super(1, FINITE, new Z[0]);
    // If m(m+1) = 2*divisor*p then one of the two consecutive
    // factors is divisible by p, so the other divides 2*divisor.
    for (long m = 1; m <= 2L * divisor; ++m) {
      final long t = m * (m + 1) / 2;
      if (t % divisor == 0 && Z.valueOf(t / divisor).isProbablePrime()) {
        add(Z.valueOf(t / divisor));
      }
    }
  }

  /** Construct the sequence. */
  public A154296() {
    this(15);
  }
}
