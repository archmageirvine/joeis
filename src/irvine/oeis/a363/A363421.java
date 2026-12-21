package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363421 a(n) = Sum_{k=0..n}(n^[not(k | n)] - n^[k | n]), where '[ ]' denotes the Iverson bracket.
 * @author Gregory Morse
 */
public class A363421 extends LambdaSequence {

  /** Construct the sequence. */
  public A363421() {
    super(0, n ->
      Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Z.valueOf(n).pow(2).subtract(Z.valueOf(n).subtract(1)
        .multiply(2).multiply(Functions.SIGMA.z(0, Z.valueOf(n)))).subtract(1));
  }
}
