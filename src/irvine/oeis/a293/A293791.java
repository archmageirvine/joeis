package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A293791 Prime 5-tuple 10000024493 + K * 30 for K = 0 to 4.
 * @author Georg Fischer, Gregory Morse
 */
public class A293791 extends FiniteSequence {

  /** Construct the sequence. */
  public A293791() {
    super(1, FINITE, new Z[0]);
    for (int k = 0; k < 5; ++k) {
      add(Z.valueOf(10000024493L + 30L * k));
    }
  }
}
