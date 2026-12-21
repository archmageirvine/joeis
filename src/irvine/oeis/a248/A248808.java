package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A248808 Irregular triangle read by rows: row n gives golden ratio base representation of Fibonacci number F_n.
 * @author Gregory Morse
 */
public class A248808 extends LambdaTable {

  /** Construct the sequence. */
  public A248808() {
    super(1, 1, r -> new Integer[] {0, Math.floorDiv(r - 1, 2)}, (n, k) ->
      Z.valueOf(n).equals(Z.TWO.multiply(k).add(1)) ? Z.valueOf(-2).multiply(k) : Z.valueOf(n)
        .subtract(Z.FOUR.multiply(k)).subtract(2));
  }
}
