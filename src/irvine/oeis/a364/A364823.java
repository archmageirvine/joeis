package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A364823 Triangle read by rows: T(n,k) = number of possible positions for four connected discs in the game "Connect Four" played on a board with n columns and k rows, 4 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A364823 extends LambdaTable {

  /** Construct the sequence. */
  public A364823() {
    super(4, 4, r -> new Integer[] {4, r}, (n, k) ->
      Z.FOUR.multiply(k).multiply(n).subtract(Z.NINE.multiply(k)).subtract(Z.NINE.multiply(n)).add(18));
  }
}
