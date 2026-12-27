package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A174596 Numbers k such that, taken together, the base-10 and base-b expansions of k are pandigital for some b &lt; 10.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A174596 extends FiniteSequence {

  /** Construct the sequence. */
  public A174596() {
    super(1, FINITE, new Z[0]);
    // The decimal representation has at most five of the ten digits.
    for (int n = 1; n < 100000; ++n) {
      final int mask = Functions.SYNDROME.i(n);
      for (int b = 6; b < 10; ++b) {
        if (Functions.DIGIT_LENGTH.i(n) + Functions.DIGIT_LENGTH.i(b, n) == 10 && (mask | Functions.SYNDROME.i(b, n)) == 1023) {
          add(Z.valueOf(n));
          break;
        }
      }
    }
  }
}
