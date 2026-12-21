package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116034 Numbers k such that phi(k) + prime(k) is a prime.
 * @author Gregory Morse
 */
public class A116034 extends FilterSequence {

  /** Construct the sequence. */
  public A116034() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).add(Functions.PRIME.z(n)).isProbablePrime());
  }
}
