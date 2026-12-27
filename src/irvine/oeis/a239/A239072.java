package irvine.oeis.a239;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239072 Maximum number of cells in an n X n square grid that can be painted such that no two orthogonally adjacent cells are painted and every unpainted cell can be reached from the edge of the grid by a series of orthogonal steps to unpainted cells.
 * @author Gregory Morse
 */
public class A239072 extends LambdaSequence {

  /** Construct the sequence. */
  public A239072() {
    super(0, n ->
      Z.valueOf(n).mod(Z.THREE).equals(Z.TWO) ? new Q(Z.valueOf(n).add(1).square(), 3).floor()
        .subtract(1) : new Q(Z.valueOf(n).add(2).multiply(n), 3).floor()
        .subtract((Z.valueOf(Z.valueOf(n).add(1).bitCount()).compareTo(Z.ONE) > 0) ? Z.ONE : Z.ZERO));
  }
}
