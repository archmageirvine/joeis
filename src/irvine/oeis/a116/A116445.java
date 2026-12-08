package irvine.oeis.a116;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A116445 Array read by antidiagonals: the binomial transform of the sequence (1,2,..n,0,0,0..) in row n.
 * @author Gregory Morse
 */
public class A116445 extends LambdaArray {

  /** Construct the sequence. */
  public A116445() {
    super(1, 0, 0, 1, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k), j -> Binomial.binomial(k, j).multiply(j + 1)));
  }
}
