package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284693 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 6.
 * @author Gregory Morse
 */
public class A284693 extends Chomp {

  /** Construct the sequence. */
  public A284693() {
    super(Statistic.GRUNDY, 6);
  }
}
