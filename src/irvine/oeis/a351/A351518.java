package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351518 a(n) = Product_{p|n, p prime} p^((pi(p)+1) mod 2).
 * @author Gregory Morse
 */
public class A351518 extends LambdaSequence {

  /** Construct the sequence. */
  public A351518() {
    super(1, n -> A351517.part(Z.valueOf(n), false));
  }
}
