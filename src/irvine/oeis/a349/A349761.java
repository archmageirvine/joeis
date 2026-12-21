package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A349761 Numbers k such that sigma(k) = A000203(k) is an abundant number (A005101) and phi(k) = A000010(k) is a deficient number (A005100).
 * @author Gregory Morse
 */
public class A349761 extends FilterSequence {

  /** Construct the sequence. */
  public A349761() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Functions.SIGMA.z(1, Functions.SIGMA.z(1, n)).compareTo(Functions.SIGMA.z(1, n)
        .multiply(2)) > 0) && (Functions.SIGMA.z(1, Functions.PHI.z(n)).compareTo(Functions.PHI.z(n)
        .multiply(2)) < 0));
  }
}
