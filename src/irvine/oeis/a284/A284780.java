package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284780 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 7.
 * @author Gregory Morse
 */
public class A284780 extends Chomp {

  /** Construct the sequence. */
  public A284780() {
    super(Statistic.GRUNDY, 7);
  }
}
