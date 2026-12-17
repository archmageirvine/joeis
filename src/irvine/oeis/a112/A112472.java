package irvine.oeis.a112;

import irvine.oeis.games.Chomp;

/**
 * A112472 Number of partitions of n which represent first player winning Chomp positions with unique winning moves.
 * @author Gregory Morse
 */
public class A112472 extends Chomp {

  /** Construct the sequence. */
  public A112472() {
    super(Statistic.UNIQUE, 0);
  }
}
