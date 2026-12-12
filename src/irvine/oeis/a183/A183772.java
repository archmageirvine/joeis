package irvine.oeis.a183;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A183772 T(n,k) = 1/32 the number of (n+1) X (k+1) binary arrays with equal numbers of 2 X 2 subblocks with sum mod two being 0 and 1.
 * @author Gregory Morse
 */
public class A183772 extends LambdaArray {

  /** Construct the sequence. */
  public A183772() {
    super(1, 1, 1, -1, (n, k) -> count(n + 1, k + 1));
  }

  static Z count(final long rows, final long columns) {
    final long blocks = Math.multiplyExact(rows - 1, columns - 1);
    // The top row, left column, and block parities determine each
    // remaining entry from the three already fixed corners.
    return (blocks & 1) == 1 ? Z.ZERO : Binomial.binomial(blocks, blocks / 2).shiftLeft(rows + columns - 1).divide(32);
  }
}
