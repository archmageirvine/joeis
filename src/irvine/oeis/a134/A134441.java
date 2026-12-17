package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A134441 Last two digits of primes of form 4n+1 (A002144), excluding 5. Leading 0's omitted.
 * @author Georg Fischer, Gregory Morse
 */
public class A134441 extends FiniteSequence {

  protected A134441(final int residue) {
    super(1, FINITE, new Z[0]);
    // Every reduced residue class modulo 100 contains primes.
    for (int k = residue; k < 100; k += 4) {
      if (k % 5 != 0) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A134441() {
    this(1);
  }
}
