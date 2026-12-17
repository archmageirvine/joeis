package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284782 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 9.
 * @author Gregory Morse
 */
public class A284782 extends Chomp {

  /** Construct the sequence. */
  public A284782() {
    super(Statistic.GRUNDY, 9);
  }
}
