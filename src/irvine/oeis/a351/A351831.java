package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A351831 Vector in the 26-dimensional even Lorentzian unimodular lattice II_25,1 used to construct the Leech lattice.
 * @author Georg Fischer, Gregory Morse
 */
public class A351831 extends FiniteSequence {

  /** Construct the sequence. */
  public A351831() {
    super(1, FINITE, new Z[0]);
    Z sum = Z.ZERO;
    for (int k = 0; k <= 24; ++k) {
      add(Z.valueOf(k));
      sum = sum.add(k * k);
    }
    add(sum.sqrt());
  }
}
