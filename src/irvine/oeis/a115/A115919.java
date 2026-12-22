package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115919 Numbers k such that sigma(k) - phi(k) is a prime number.
 * @author Gregory Morse
 */
public class A115919 extends FilterSequence {

  /** Construct the sequence. */
  public A115919() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).subtract(Functions.PHI.z(n)).isProbablePrime());
  }
}
