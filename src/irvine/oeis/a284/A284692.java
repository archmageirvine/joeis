package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284692 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 5.
 * @author Gregory Morse
 */
public class A284692 extends Chomp {

  /** Construct the sequence. */
  public A284692() {
    super(Statistic.GRUNDY, 5);
  }
}
