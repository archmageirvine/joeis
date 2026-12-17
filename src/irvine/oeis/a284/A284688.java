package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284688 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 2.
 * @author Gregory Morse
 */
public class A284688 extends Chomp {

  /** Construct the sequence. */
  public A284688() {
    super(Statistic.GRUNDY, 2);
  }
}
