package irvine.oeis.a112;

import irvine.oeis.games.Chomp;

/**
 * A112471 Number of partitions of n which represent first player winning Chomp positions.
 * @author Gregory Morse
 */
public class A112471 extends Chomp {

  /** Construct the sequence. */
  public A112471() {
    super(Statistic.WINNING, 0);
  }
}
