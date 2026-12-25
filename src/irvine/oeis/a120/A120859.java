package irvine.oeis.a120;

import irvine.oeis.triangle.IteratedDispersion;

/**
 * A120859 Dispersion of the sequence ([r*n] + 1: n &gt;= 1), where r = 3 + 8^(1/2): square array D(n,m) (n, m &gt;= 1), read by ascending antidiagonals.
 * @author Gregory Morse
 */
public class A120859 extends IteratedDispersion {

  /** Construct the sequence. */
  public A120859() {
    super(n -> n.multiply(3).add(n.square().multiply(8).sqrt()).add(1), true);
  }
}
