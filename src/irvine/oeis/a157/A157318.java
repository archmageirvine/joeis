package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.Spanish;

/**
 * A157318 Numbers in Spanish that do not use the letter I.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A157318 extends FiniteSequence {

  /** Construct the sequence. */
  public A157318() {
    super(1, FINITE, new Z[0]);
    // Every Spanish hundreds word contains i, as does "mil".
    for (int k = 1; k < 100; ++k) {
      if (!Spanish.SINGLETON.toText(k).contains("i")) {
        add(Z.valueOf(k));
      }
    }
  }
}
