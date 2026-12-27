package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A259878 Gobel's sequence A003504 read mod 43.
 * @author Georg Fischer, Gregory Morse
 */
public class A259878 extends FiniteSequence {

  /** Construct the sequence. */
  public A259878() {
    super(0, FINITE, new Z[0]);
    final Z mod = Z.valueOf(43);
    add(Z.ONE);
    Z t = Z.TWO;
    for (int n = 1; n < 43; ++n) {
      add(t);
      if (n < 42) {
        t = t.multiply(t.add(n)).multiply(Z.valueOf(n + 1).modInverse(mod)).mod(mod);
      }
    }
  }
}
