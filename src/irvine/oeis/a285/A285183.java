package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A285183 Nearest integer to n*omega(n)/phi(n).
 * @author Gregory Morse
 */
public class A285183 extends LambdaSequence {

  /** Construct the sequence. */
  public A285183() {
    super(1, n -> {
      final Z phi = Functions.PHI.z(n);
      return Functions.OMEGA.z(n).multiply(n).add(phi.divide2()).divide(phi);
    });
  }
}
