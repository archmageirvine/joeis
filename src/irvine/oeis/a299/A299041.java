package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A299041 Irregular table: T(n,k) equals the number of alignments of length k of n strings each of length 3.
 * @author Gregory Morse
 */
public class A299041 extends LambdaTable {

  /** Construct the sequence. */
  public A299041() {
    super(1, 1, r -> new Integer[] {3, 3 * r}, (n, k) ->
      Integers.SINGLETON.sum(0, k, i -> Z.NEG_ONE.pow(Z.valueOf(k).subtract(i))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i)))
        .multiply(Functions.BINOMIAL.z(Z.valueOf(i), Z.THREE).pow(n))));
  }
}
