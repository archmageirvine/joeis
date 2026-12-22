package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A193960 Mirror of the triangle A193959.
 * @author Gregory Morse
 */
public class A193960 extends LambdaTable {

  /** Construct the sequence. */
  public A193960() {
    super(0, 0, r -> new Integer[] {0, r}, (n, k) ->
      n == 0 ? Z.ONE : Integers.SINGLETON.sum(Math.max(1, k), n, j -> Z.valueOf(j).square()
        .multiply(Functions.FIBONACCI.z(j - k + 1))));
  }
}
