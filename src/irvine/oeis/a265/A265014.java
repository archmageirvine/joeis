package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A265014 Triangle read by rows: T(n,k) = number of neighbors in n-dimensional lattice for generalized neighborhood given with parameter k.
 * @author Gregory Morse
 */
public class A265014 extends LambdaTable {

  /** Construct the sequence. */
  public A265014() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Integers.SINGLETON.sum(1, k, r -> Z.ONE.shiftLeft(r).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(r)))));
  }
}
