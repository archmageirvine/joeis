package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A340762 Numbers k such that iterations of phi(k), phi(phi(k)), ... end in ... 4, 2, 1.
 * @author Gregory Morse
 */
public class A340762 extends FilterSequence {

  /** Construct the sequence. */
  public A340762() {
    super(1, new A000027(), n -> {
      Z k = n;
      while (k.compareTo(Z.FOUR) > 0) {
        k = Functions.PHI.z(k);
      }
      return k.equals(Z.FOUR);
    });
  }
}
