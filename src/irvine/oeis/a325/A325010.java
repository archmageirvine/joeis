package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A325010 Triangle read by rows: T(n,k) is the number of chiral pairs of colorings of the facets of a regular n-dimensional orthotope using exactly k colors. Row n has 2n columns.
 * @author Gregory Morse
 */
public class A325010 extends LambdaTable {

  /** Construct the sequence. */
  public A325010() {
    super(1, 1, r -> new Integer[] {1, 2 * r}, (n, k) ->
      Integers.SINGLETON.sum(0, Z.valueOf(k).subtract(2).longValueExact(),
        j -> Functions.BINOMIAL.z(Z.valueOf(j).subtract(k).subtract(1), Z.valueOf(j))
        .multiply(Functions.BINOMIAL.z(Functions.BINOMIAL.z(Z.valueOf(k).subtract(j), Z.TWO),
        Z.valueOf(n)))));
  }
}
