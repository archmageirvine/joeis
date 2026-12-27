package irvine.oeis.a342;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A342730 a(n) = floor((frac(e*n) + 1) * prime(n+1)).
 * @author Gregory Morse
 */
public class A342730 extends LambdaSequence {

  /** Construct the sequence. */
  public A342730() {
    super(0, n -> n == 0 ? Z.TWO : CR.E.multiply(n).frac().add(CR.ONE).multiply(Functions.PRIME.z(n + 1)).floor());
  }
}
