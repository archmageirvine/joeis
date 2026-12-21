package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116035 Numbers k such that k + phi(k) + sigma(k) is a prime.
 * @author Gregory Morse
 */
public class A116035 extends FilterSequence {

  /** Construct the sequence. */
  public A116035() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(Functions.PHI.z(n)).add(Functions.SIGMA.z(1, n)).isProbablePrime());
  }
}
