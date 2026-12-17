package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284978 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 7.
 * @author Gregory Morse
 */
public class A284978 extends Chomp {

  /** Construct the sequence. */
  public A284978() {
    super(Statistic.SELF, 7);
  }
}
