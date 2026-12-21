package irvine.oeis.a121;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A121692 Triangle read by rows: T(n,k) is the number of deco polyominoes of height n and vertical height (i.e., number of rows) k (1 &lt;= k &lt;= n). A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121692 extends LambdaTable {

  private static BiFunction<Integer, Integer, Z> heights() {
    final List<Z[]> rows = new ArrayList<>();
    rows.add(new Z[] {Z.ONE});
    rows.add(new Z[] {Z.ZERO, Z.ONE});
    return (n, k) -> {
      while (rows.size() <= n) {
        final Z[] prev = rows.get(rows.size() - 1);
        final Z[] row = new Z[prev.length + 1];
        row[0] = Z.ZERO;
        Z sum = Z.ZERO;
        for (int j = 1; j < prev.length; ++j) {
          sum = sum.add(prev[j - 1]);
          row[j] = prev[j].multiply(j).add(prev[j - 1]).add(sum);
        }
        row[prev.length] = Z.ONE;
        rows.add(row);
      }
      return rows.get(n)[k];
    };
  }

  /** Construct the sequence. */
  public A121692() {
    super(1, 1, n -> new Integer[] {1, n}, heights());
  }
}
