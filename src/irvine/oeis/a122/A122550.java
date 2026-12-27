package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A122550 Floor of the slanted side of a right trapezoid formed by 3 consecutive primes.
 * @author Gregory Morse
 */
public class A122550 extends LambdaSequence {

  /** Construct the sequence. */
  public A122550() {
    super(1, n -> {
      final Z p1 = Functions.PRIME.z(n);
      final Z p2 = Functions.PRIME.z(Z.valueOf(n).add(1));
      final Z p3 = Functions.PRIME.z(Z.valueOf(n).add(2));
      final Z y = p3.subtract(p1);
      return Functions.SQRT.z(p2.square().add(y.square()));
    });
  }
}
