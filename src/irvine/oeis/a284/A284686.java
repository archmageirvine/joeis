package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284686 a(n) is the total number of all winning moves for all partitions of n which represent Chomp positions.
 * @author Gregory Morse
 */
public class A284686 extends Chomp {

  /** Construct the sequence. */
  public A284686() {
    super(Statistic.MOVES, 0);
  }
}
