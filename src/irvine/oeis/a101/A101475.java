package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A101475 Triangle T(n,k) read by rows: number of lattice paths from (0,0) to (0,2n) with steps (1,1) or (1,-1) that stay between the lines y=0 and y=k.
 * @author Gregory Morse
 */
public class A101475 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A101475() {
    super(0, 0, 0, (n, k) ->
      Integers.SINGLETON.sum(0, n, i -> Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.valueOf(n)
        .subtract(Z.valueOf(k).add(2).multiply(i))).subtract(Functions.BINOMIAL.z(Z.TWO.multiply(n),
        Z.valueOf(k).add(2).multiply(i).add(n).add(k).add(1)))));
  }
}
