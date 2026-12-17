package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107221 Numbers such that sum of digits is 7 and product of digits is 8.
 * @author Georg Fischer
 */
public class A107221 extends FiniteSequence {

  /** Construct the sequence. */
  public A107221() {
    super(1, FINITE, new Z[0]);
    // Both 2+4 and 2+2+2 leave room for just one 1.
    for (int k = 1; k < 10000; ++k) {
      if (Functions.DIGIT_SUM.i(k) == 7 && Functions.DIGIT_PRODUCT.l(k) == 8) {
        add(Z.valueOf(k));
      }
    }
  }
}
