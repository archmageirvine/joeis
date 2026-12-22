package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363734 a(n) = Sum_{k=0..n} n^divides(k, n), where divides(k, n) = 1 if k divides n, otherwise 0.
 * @author Gregory Morse
 */
public class A363734 extends LambdaSequence {

  /** Construct the sequence. */
  public A363734() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ZERO : Z.valueOf(n).add(1).add(Z.valueOf(n).subtract(1)
        .multiply(Functions.SIGMA.z(0, Z.valueOf(n)))));
  }
}
