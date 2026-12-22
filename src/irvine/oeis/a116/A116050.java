package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116050 n+sigma(n)+sigma(sigma(n)) is a prime.
 * @author Gregory Morse
 */
public class A116050 extends FilterSequence {

  /** Construct the sequence. */
  public A116050() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.add(Functions.SIGMA.z(1, n)).add(Functions.SIGMA.z(1, Functions.SIGMA.z(1, n))).isProbablePrime());
  }
}
