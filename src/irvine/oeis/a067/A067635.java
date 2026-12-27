package irvine.oeis.a067;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A067635 a(1) = 1; set of digits of a(n)^2 is a proper subset of the set of digits of a(n+1)^2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A067635 extends FiniteSequence {

  /** Construct the sequence. */
  public A067635() {
    super(1, FINITE, new Z[0]);
    int mask = 0;
    for (long k = 1; mask != 1023; ++k) {
      final int digits = Functions.SYNDROME.i(k * k);
      if (digits != mask && (digits & mask) == mask) {
        add(Z.valueOf(k));
        mask = digits;
      }
    }
  }
}
