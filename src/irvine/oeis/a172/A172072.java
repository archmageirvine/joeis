package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A172072 Numbers k such that either prime(k) - 5/2 +- 7/2 is prime.
 * @author Gregory Morse
 */
public class A172072 extends FilterSequence {

  /** Construct the sequence. */
  public A172072() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.equals(Z.valueOf(1)) || Functions.PRIME.z(n).subtract(6).isProbablePrime());
  }
}
