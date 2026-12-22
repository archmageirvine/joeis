package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116045 n+phi(n)+phi(phi(n)) is a prime.
 * @author Gregory Morse
 */
public class A116045 extends FilterSequence {

  /** Construct the sequence. */
  public A116045() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.add(Functions.PHI.z(n)).add(Functions.PHI.z(Functions.PHI.z(n))).isProbablePrime());
  }
}
