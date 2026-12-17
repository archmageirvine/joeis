package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284690 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 4.
 * @author Gregory Morse
 */
public class A284690 extends Chomp {

  /** Construct the sequence. */
  public A284690() {
    super(Statistic.GRUNDY, 4);
  }
}
