package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A186432 Triangle associated with the set S of squares {0,1,4,9,16,...}.
 * @author Gregory Morse
 */
public class A186432 extends LambdaTable {

  /** Construct the sequence. */
  public A186432() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      Functions.BINOMIAL.z(Z.TWO.multiply(n), Z.TWO.multiply(k)).multiply(2)
        .subtract((Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : Z.ZERO));
  }
}
