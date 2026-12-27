package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A213880 a(n) = sum of n-digit numbers with distinct nonzero digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A213880 extends FiniteSequence {

  /** Construct the sequence. */
  public A213880() {
    super(1, FINITE, new Z[0]);
    // Each nonzero digit occurs equally often in every position.
    long multiplicity = 1;
    long repunit = 0;
    for (int n = 1; n <= 9; ++n) {
      repunit = 10 * repunit + 1;
      add(Z.valueOf(45 * repunit * multiplicity));
      multiplicity *= 9 - n;
    }
  }
}
