package irvine.oeis.a120;

import irvine.oeis.triangle.PellDispersion;

/**
 * A120862 Fixed-j dispersion for Q = 13: array D(g,h) (g, h &gt;= 1), read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A120862 extends PellDispersion {

  /** Construct the sequence. */
  public A120862() {
    super(11, n -> n.multiply(4).add(n.add(n.square().multiply(13).sqrt()).divide2().multiply(3)));
  }
}
