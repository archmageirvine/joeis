package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A175623 Triangle read by rows: T(n,k) = prime(k)^(n-1) mod n, 1&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A175623 extends LambdaTable {

  /** Construct the sequence. */
  public A175623() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Functions.PRIME.z(k).pow(Z.valueOf(n).subtract(1)).mod(Z.valueOf(n)));
  }
}
