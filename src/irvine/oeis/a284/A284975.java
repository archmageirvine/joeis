package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284975 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 4.
 * @author Gregory Morse
 */
public class A284975 extends Chomp {

  /** Construct the sequence. */
  public A284975() {
    super(Statistic.SELF, 4);
  }
}
