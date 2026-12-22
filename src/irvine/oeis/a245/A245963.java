package irvine.oeis.a245;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A245963 Triangle read by rows: T(n,k) is the number of maximal hypercubes Q(p) in the Fibonacci cube Gamma(n) (i.e., Q(p) is an induced subgraph of Gamma(n) that is not a subgraph of a subgraph of Gamma(n) that is isomorphic to the hypercube Q(p+1)).
 * @author Gregory Morse
 */
public class A245963 extends LambdaTable {

  /** Construct the sequence. */
  public A245963() {
    super(0, 0, r -> new Integer[] {0, -Math.floorDiv(-r, 2)}, (n, k) ->
      Functions.BINOMIAL.z(Z.valueOf(k).add(1), Z.valueOf(n).subtract(Z.TWO.multiply(k)).add(1)));
  }
}
