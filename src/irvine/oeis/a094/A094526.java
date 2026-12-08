package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A094526 Square array of binomial transforms read by antidiagonals.
 * @author Gregory Morse
 */
public class A094526 extends LambdaArray {

  /** Construct the sequence. */
  public A094526() {
    super(0, (n, k) -> Integers.SINGLETON.sum(0, 3,
        j -> Binomial.binomial(n, j).multiply(Binomial.binomial(k, j)).multiply(Functions.FACTORIAL.z(j))));
  }
}
