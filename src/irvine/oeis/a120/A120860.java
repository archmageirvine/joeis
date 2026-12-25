package irvine.oeis.a120;

import irvine.oeis.triangle.PellDispersion;

/**
 * A120860 Fixed-j dispersion for Q = 8: Square array D(g,h) (g, h &gt;= 1), read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A120860 extends PellDispersion {

  /** Construct the sequence. */
  public A120860() {
    super(6, n -> n.multiply(3).add(n.square().multiply2().sqrt().multiply2()));
  }
}
