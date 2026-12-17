package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284781 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 8.
 * @author Gregory Morse
 */
public class A284781 extends Chomp {

  /** Construct the sequence. */
  public A284781() {
    super(Statistic.GRUNDY, 8);
  }
}
