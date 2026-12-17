package irvine.oeis.a080;

import irvine.oeis.games.CubeCornerDistances;

/**
 * A080628 Consider 3 X 3 X 3 Rubik cube, but only allow the &lt;U, R&gt; group to act; sequence gives number of positions that are exactly n moves from the start.
 * @author Georg Fischer
 */
public class A080628 extends CubeCornerDistances {

  /** Construct the sequence. */
  public A080628() {
    super(2, 2);
  }
}
