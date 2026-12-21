package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A253580 A fractal tree, read by rows: for n &gt; 1: T(n,0) = T(n-1,0)+2, T(n,2*n) = T(n-1,0)+3, and for k=1..2*n-1: T(n,k) = T(n-1,k-1).
 * @author Gregory Morse
 */
public class A253580 extends LambdaTable {

  /** Construct the sequence. */
  public A253580() {
    super(0, 0, r -> new Integer[] {0, 2 * r}, (n, k) ->
      Z.valueOf(n).subtract(k).abs().multiply(2).subtract((Z.valueOf(k)
        .compareTo(Z.valueOf(n)) < 0) ? Z.ONE : Z.ZERO));
  }
}
