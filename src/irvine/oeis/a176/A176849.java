package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A176849 Triangle read by rows which contains the (6n)-th row of the Pascal triangle in row n.
 * @author Gregory Morse
 */
public class A176849 extends LambdaTable {

  /** Construct the sequence. */
  public A176849() {
    super(0, 0, r -> new Integer[] {0, 6 * r}, (n, k) -> Functions.BINOMIAL.z(Z.SIX.multiply(n), Z.valueOf(k)));
  }
}
