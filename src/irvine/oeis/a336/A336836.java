package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.a003.A003961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336836 Number of iterations of x -&gt; A003961(x) needed before A003961(x) &lt; 2x, when starting from x=n, or -1 if such a number is never reached.
 * @author Gregory Morse
 */
public class A336836 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A336836() {
    super(1, new A000027(), n -> {
      // For each fixed prime exponent the ratio of successive primes tends to 1.
      final A003961 shift = new A003961();
      Z x = n;
      long k = 0;
      while (true) {
        final Z y = shift.a(x);
        if (y.compareTo(x.multiply2()) < 0) {
          return Z.valueOf(k);
        }
        x = y;
        ++k;
      }
    });
  }
}
