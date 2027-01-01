package irvine.oeis.a301;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301759 Semiperiods of the Fibonacci sequence mod n.
 * @author Gregory Morse
 */
public class A301759 extends LambdaSequence {

  /** Construct the sequence. */
  public A301759() {
    super(1, n -> {
      long a = 0;
      long b = 1 % n;
      long k = 0;
      do {
        final long c = (a + b) % n;
        a = b;
        b = c;
        ++k;
      } while (a != 0 || (b != 1 && b != n - 1));
      return Z.valueOf(k);
    });
  }
}
