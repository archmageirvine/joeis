package irvine.oeis.a364;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364894 a(n) = floor(4*n^2 + 7*n - sqrt(n)*log(n)) - floor(n/3).
 * @author Gregory Morse
 */
public class A364894 extends LambdaSequence {

  /** Construct the sequence. */
  public A364894() {
    super(1, n -> Z.valueOf(n).multiply(4).add(7).multiply(n).subtract(n / 3).subtract(n == 1 ? Z.ZERO : CR.valueOf(n).sqrt().multiply(CR.valueOf(n).log()).ceil()));
  }
}
