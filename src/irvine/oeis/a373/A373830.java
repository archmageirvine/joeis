package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A373830 a(n) = 1 if the primorial base representation of n has alternating digit sum that is a multiple of 3, otherwise 0.
 * @author Gregory Morse
 */
public class A373830 extends LambdaSequence {

  /** Construct the sequence. */
  public A373830() {
    super(0, n -> PrimorialDigits.alternatingSum(Z.valueOf(n)) % 3 == 0 ? Z.ONE : Z.ZERO);
  }
}
