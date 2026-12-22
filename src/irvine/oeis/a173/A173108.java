package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A173108 Triangle, A000110 in every column &gt; 0, shifted down twice.
 * @author Gregory Morse
 */
public class A173108 extends LambdaTable {

  /** Construct the sequence. */
  public A173108() {
    super(0, 0, r -> new Integer[] {0, Math.floorDiv(r, 2)}, (n, k) -> Functions.BELL.z(Z.valueOf(n).subtract(Z.TWO.multiply(k))));
  }
}
