package irvine.oeis.a285;

import irvine.oeis.games.Chomp;

/**
 * A285007 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 10.
 * @author Gregory Morse
 */
public class A285007 extends Chomp {

  /** Construct the sequence. */
  public A285007() {
    super(Statistic.SELF, 10);
  }
}
