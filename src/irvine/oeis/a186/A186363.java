package irvine.oeis.a186;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000111;
import irvine.oeis.triangle.MarkedCycleTriangle;

/**
 * A186363 Triangle read by rows: T(n,k) is the number of cycle-up-down permutations of {1,2,...,n} having k fixed points (0 &lt;= k &lt;= n). A permutation is said to be cycle-up-down if it is a product of up-down cycles. A cycle (b(1), b(2), ...) is said to be up-down if, when written with its smallest element in the first position, it satisfies b(1) &lt; b(2) &gt; b(3) &lt; ... .
 * @author Gregory Morse
 */
public class A186363 extends MarkedCycleTriangle {

  /** Construct the sequence. */
  public A186363() {
    this(DirectSequence.create(new A000111()));
  }

  private A186363(final DirectSequence up) {
    super(0, 1, n -> n, n -> 1,
      n -> n == 1 ? Z.ONE : Z.ZERO, n -> up.a(n - 1));
  }
}
