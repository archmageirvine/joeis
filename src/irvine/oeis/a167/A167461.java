package irvine.oeis.a167;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A167461 Anagram multiples of 123456789.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A167461 extends FiniteSequence {

  /** Construct the sequence. */
  public A167461() {
    super(1, FINITE, new Z[0]);
    for (long n = 1234567890L; n <= 9876543210L; n += 123456789) {
      if (Functions.SYNDROME.i(n) == 1023) {
        add(Z.valueOf(n));
      }
    }
  }
}
