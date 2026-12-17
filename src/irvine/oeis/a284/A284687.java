package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284687 The number of partitions of n which represent Chomp positions with Sprague-Grundy value 1.
 * @author Gregory Morse
 */
public class A284687 extends Chomp {

  /** Construct the sequence. */
  public A284687() {
    super(Statistic.GRUNDY, 1);
  }
}
