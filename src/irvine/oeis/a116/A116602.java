package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116602 Values n such that prime(2*n) mod 12 == 5.
 * @author Gregory Morse
 */
public class A116602 extends FilterSequence {

  /** Construct the sequence. */
  public A116602() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(n.multiply(2)).mod(Z.valueOf(12)).equals(Z.valueOf(5)));
  }
}
