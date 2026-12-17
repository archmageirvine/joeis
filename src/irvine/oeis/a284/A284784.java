package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284784 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 10.
 * @author Gregory Morse
 */
public class A284784 extends Chomp {

  /** Construct the sequence. */
  public A284784() {
    super(Statistic.GRUNDY, 10);
  }
}
