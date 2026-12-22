package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A174551 Triangular array T(n,k): functions f:{1,2,...,n}-&gt; {1,2,...,n} such that each of k fixed (but arbitrary) elements are in the image of f.
 * @author Gregory Morse
 */
public class A174551 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A174551() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Z.NEG_ONE.pow(i).multiply(Functions.BINOMIAL.z(Z.valueOf(k),
        Z.valueOf(i))).multiply(Z.valueOf(n).subtract(i).pow(n))));
  }
}
