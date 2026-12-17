package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284689 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 3.
 * @author Gregory Morse
 */
public class A284689 extends Chomp {

  /** Construct the sequence. */
  public A284689() {
    super(Statistic.GRUNDY, 3);
  }
}
