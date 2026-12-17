package irvine.oeis.a112;

import irvine.oeis.games.Chomp;

/**
 * A112473 Number of partitions of n which represent first player winning Chomp positions with multiple winning moves.
 * @author Gregory Morse
 */
public class A112473 extends Chomp {

  /** Construct the sequence. */
  public A112473() {
    super(Statistic.MULTIPLE, 0);
  }
}
