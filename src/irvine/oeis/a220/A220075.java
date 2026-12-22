package irvine.oeis.a220;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A220075 Partial sums in rows of A220073, triangle read by rows.
 * @author Gregory Morse
 */
public class A220075 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A220075() {
    super(1, 1, 1, (n, k) ->
      Integers.SINGLETON.sum(1, k, i -> Z.valueOf(n).subtract(i)
        .add(1).equals(Z.ONE) ? Z.valueOf(n) : (Z.valueOf(n).subtract(i)
        .add(1).equals(Z.valueOf(n)) ? Z.valueOf(n).subtract(1) : Z.valueOf(n).subtract(i).add(1)
        .multiply(2).subtract(n).subtract((Z.valueOf(n).subtract(i).add(1).multiply(2)
        .compareTo(Z.valueOf(n).add(1)) <= 0) ? Z.TWO : Z.ONE).abs())));
  }
}
