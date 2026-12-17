package irvine.oeis.a285;

import irvine.oeis.games.Chomp;

/**
 * A285005 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 8.
 * @author Gregory Morse
 */
public class A285005 extends Chomp {

  /** Construct the sequence. */
  public A285005() {
    super(Statistic.SELF, 8);
  }
}
