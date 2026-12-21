package irvine.oeis.a153;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A153274 Triangle, read by rows, T(n,k) = k^(n+1) * Pochhammer(1/k, n+1).
 * @author Gregory Morse
 */
public class A153274 extends LambdaTable {

  /** Construct the sequence. */
  public A153274() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) -> Integers.SINGLETON.product(0, n, j -> Z.valueOf(j).multiply(k).add(1)));
  }
}
