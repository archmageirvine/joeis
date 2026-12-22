package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A369119 a(n) = (n + 1)^[is_prime(n + 1)] * n!.
 * @author Gregory Morse
 */
public class A369119 extends LambdaSequence {

  /** Construct the sequence. */
  public A369119() {
    super(0, n ->
      Functions.FACTORIAL.z(n).multiply(Z.valueOf(n).add(1).isProbablePrime() ? Z.valueOf(n)
        .add(1) : Z.ONE));
  }
}
