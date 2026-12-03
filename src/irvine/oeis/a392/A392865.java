package irvine.oeis.a392;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392865 a(n) = n mod A117366(n), where A117366 gives the smallest prime greater than the largest prime dividing n.
 * @author Gregory Morse
 */
public class A392865 extends LambdaSequence {

  /** Construct the sequence. */
  public A392865() {
    super(1, n -> residue(Z.valueOf(n)));
  }

  static Z modulus(final Z n) {
    return Functions.NEXT_PRIME.z(Jaguar.factor(n).largestPrimeFactor());
  }

  static Z residue(final Z n) {
    return n.mod(modulus(n));
  }
}
