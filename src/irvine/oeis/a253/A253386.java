package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A253386 Suffixes of 3991687693967 (left-truncatable prime).
 * @author Georg Fischer, Gregory Morse
 */
public class A253386 extends FiniteSequence {

  /** Construct the sequence. */
  public A253386() {
    super(1, FINITE, new Z[0]);
    final long n = 3991687693967L;
    long mod = 1;
    do {
      mod *= 10;
      add(Z.valueOf(n % mod));
    } while (mod <= n);
  }
}
