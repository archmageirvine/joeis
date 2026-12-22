package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116033 Numbers k such that sigma(k) plus the k-th prime is a prime.
 * @author Gregory Morse
 */
public class A116033 extends FilterSequence {

  /** Construct the sequence. */
  public A116033() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).add(Functions.PRIME.z(n)).isProbablePrime());
  }
}
