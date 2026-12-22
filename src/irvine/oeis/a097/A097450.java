package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A097450 If n is square, replace with the sqrt(n)-th prime.
 * @author Gregory Morse
 */
public class A097450 extends LambdaSequence {

  /** Construct the sequence. */
  public A097450() {
    super(1, n -> Z.valueOf(n).isSquare() ? Functions.PRIME.z(Z.valueOf(n).sqrt()) : Z.valueOf(n));
  }
}
