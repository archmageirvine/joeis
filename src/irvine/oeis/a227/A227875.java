package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A227875 Fibonacci numbers which are perfect powers.
 * @author Georg Fischer, Gregory Morse
 */
public class A227875 extends FiniteSequence {

  /** Construct the sequence. */
  public A227875() {
    super(1, FINITE, new Z[0]);
    // Bugeaud, Mignotte and Siksek rule out indices above 12.
    for (int k = 0; k <= 12; ++k) {
      final Z f = Functions.FIBONACCI.z(k);
      if (k != 2 && (f.isSquare() || f.isPower() != null)) {
        add(f);
      }
    }
  }
}
