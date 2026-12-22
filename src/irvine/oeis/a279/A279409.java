package irvine.oeis.a279;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTable;

/**
 * A279409 Triangle read by rows: T(n,m) (n&gt;=m&gt;=1) = maximum number of nonattacking kings on an n X m toroidal board.
 * @author Gregory Morse
 */
public class A279409 extends LambdaTable {

  /** Construct the sequence. */
  public A279409() {
    super(1, 1, r -> new Integer[] {1, r}, (n, k) ->
      Z.valueOf(k).equals(Z.ONE) ? (Z.valueOf(n).equals(Z.ONE) ? Z.ONE : new Q(n,
        2).floor()) : new Q(new Q(n, 2).floor().multiply(k).min(new Q(k, 2).floor().multiply(n)),
        2).floor());
  }
}
