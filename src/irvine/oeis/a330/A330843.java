package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A330843 Square array T(n,k) = [x^n] ((1+x)^(k+1) / (1-x)^(k-1))^n, n&gt;=0, k&gt;=0, read by descending antidiagonals.
 * @author Gregory Morse
 */
public class A330843 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A330843() {
    super(0, 0, 0, -1, (n, k) ->
      Integers.SINGLETON.sum(0, n, j -> Functions.BINOMIAL.z(Z.valueOf(k).add(1).multiply(n),
        Z.valueOf(j)).multiply(Functions.BINOMIAL.z(Z.valueOf(k).multiply(n).subtract(j).subtract(1),
        Z.valueOf(n).subtract(j)))));
  }
}
