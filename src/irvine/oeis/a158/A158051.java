package irvine.oeis.a158;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A158051 Primes in which a digit is square of another digit in the same prime.
 * @author Gregory Morse
 */
public class A158051 extends FilterSequence {

  /** Construct the sequence. */
  public A158051() {
    super(1, new A000040(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return c[0] > 1 || c[1] > 1 || (c[2] > 0 && c[4] > 0) || (c[3] > 0 && c[9] > 0);
    });
  }
}
