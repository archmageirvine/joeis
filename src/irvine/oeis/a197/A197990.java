package irvine.oeis.a197;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A197990 Number of binary arrangements of total n 1's, without adjacent 1's on n X n torus connected n-s.
 * @author Gregory Morse
 */
public class A197990 extends LambdaSequence {

  /** Construct the sequence. */
  public A197990() {
    super(0, n ->
      (Z.valueOf(n).compareTo(Z.ONE) <= 0) ? Z.ONE : Functions.BINOMIAL.z(Z.valueOf(n).pow(2)
        .subtract(n).subtract(1), Z.valueOf(n).subtract(1)).multiply(n).add(Z.valueOf(-1).pow(n)
        .multiply(n)));
  }
}
