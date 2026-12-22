package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A274206 a(n) = the last nonzero digit of n followed by all the trailing zeros of n.
 * @author Gregory Morse
 */
public class A274206 extends LambdaSequence {

  /** Construct the sequence. */
  public A274206() {
    super(1, n ->
      Z.valueOf(n).mod(Z.valueOf(10).pow(Functions.VALUATION.z(Z.valueOf(n), Z.valueOf(10)).add(1))));
  }
}
