package irvine.oeis.a238;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A238362 Primes p such that A000120(p - 1) = A000120(p + 1) = 2^k for some k.
 * @author Gregory Morse
 */
public class A238362 extends FilterSequence {

  /** Construct the sequence. */
  public A238362() {
    super(1, new A000040(), n -> {
      final int w = n.subtract(1).bitCount();
      return w == n.add(1).bitCount() && Integer.bitCount(w) == 1;
    });
  }
}
