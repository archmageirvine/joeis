package irvine.oeis.a256;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A256595 Triangle A074909(n) with 0's as second column.
 * @author Gregory Morse
 */
public class A256595 extends LambdaTriangle {

  /** Construct the sequence. */
  public A256595() {
    super(0, (n, k) -> k == 1 ? Z.ZERO : Binomial.binomial(n + 1, k));
  }
}
