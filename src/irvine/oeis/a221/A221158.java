package irvine.oeis.a221;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A221158 Fibonacci numbers with two 1's in the binary representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A221158 extends FiniteSequence {

  /** Construct the sequence. */
  public A221158() {
    super(1, FINITE, new Z[0]);
    // Elkies' classification rules out solutions beyond F(12).
    for (int k = 1; k <= 12; ++k) {
      final Z f = Functions.FIBONACCI.z(k);
      if (f.bitCount() == 2) {
        add(f);
      }
    }
  }
}
