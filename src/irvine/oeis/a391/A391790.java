package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.HankelPermanentSequence;

/**
 * A391790 a(n) is the permanent of the n-th order Hankel matrix M(n) whose generic element is given by M(i,j) = phi(i+j) with i,j = 0, ..., n-1 and M(0,0) = 0.
 * @author Gregory Morse
 */
public class A391790 extends HankelPermanentSequence {

  /** Construct the sequence. */
  public A391790() {
    super(new LambdaSequence(0, n -> n == 0 ? Z.ZERO : Functions.PHI.z(n)));
  }
}
