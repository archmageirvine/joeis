package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A373604 a(n) = 1 if the primorial base representation of 6*n has alternating digit sum (A373605) that is a multiple of 3, otherwise 0.
 * @author Gregory Morse
 */
public class A373604 extends LambdaSequence {

  /** Construct the sequence. */
  public A373604() {
    super(0, n -> PrimorialDigits.alternatingSum(Z.valueOf(n).multiply(6)) % 3 == 0 ? Z.ONE : Z.ZERO);
  }
}
