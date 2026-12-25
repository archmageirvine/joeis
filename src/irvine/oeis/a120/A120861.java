package irvine.oeis.a120;

import irvine.oeis.triangle.PellDispersion;

/**
 * A120861 Fixed-k dispersion for Q = 8: Square array D(g,h) (g, h &gt;= 1), read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A120861 extends PellDispersion {

  /** Construct the sequence. */
  public A120861() {
    super(6, n -> n.multiply(3).add(n.square().multiply2().sqrt().multiply2()).add(2));
  }
}
