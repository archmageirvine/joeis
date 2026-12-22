package irvine.oeis.a279;

import irvine.math.q.Q;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A279408 Triangle read by rows: T(n,m) (n&gt;=m&gt;=1) = domination number for kings' graph on an n X m toroidal board.
 * @author Gregory Morse
 */
public class A279408 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A279408() {
    super(1, 1, 1, (n, k) ->
      new Q(new Q(n, 3).ceiling().multiply(k).max(new Q(k, 3).ceiling().multiply(n)), 3).ceiling());
  }
}
