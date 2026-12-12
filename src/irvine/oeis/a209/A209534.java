package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A209534 T(n,k)=Half the number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having exactly two distinct clockwise edge differences.
 * @author Gregory Morse
 */
public class A209534 extends LambdaArray {

  /** Construct the sequence. */
  public A209534() {
    super(1, 1, 1, -1, (n, k) -> count(n + 1, k + 1));
  }

  static Z count(final long rows, final long columns) {
    final long cells = Math.multiplyExact(rows, columns);
    // The two differences in a block are opposite. Sharing an edge
    // forces the same absolute difference throughout the array.
    // Difference 2 gives two checkerboards. For difference 1, one
    // parity class is 1 and every cell of the other is 0 or 2.
    return Z.ONE.shiftLeft(cells / 2 - 1).add(Z.ONE.shiftLeft((cells - 1) / 2)).add(1);
  }
}
