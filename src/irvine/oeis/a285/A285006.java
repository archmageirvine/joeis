package irvine.oeis.a285;

import irvine.oeis.games.Chomp;

/**
 * A285006 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 9.
 * @author Gregory Morse
 */
public class A285006 extends Chomp {

  /** Construct the sequence. */
  public A285006() {
    super(Statistic.SELF, 9);
  }
}
