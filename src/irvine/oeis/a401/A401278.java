package irvine.oeis.a401;

import irvine.oeis.games.Chomp;

/**
 * A401278 Triangle read by rows: T(n,k) is the number of partitions of n which represent Chomp positions with Sprague-Grundy value k, 0 &lt;= k &lt; n.
 * @author Gregory Morse
 */
public class A401278 extends Chomp {

  /** Construct the sequence. */
  public A401278() {
    super(Statistic.TRIANGLE, 0);
  }
}
