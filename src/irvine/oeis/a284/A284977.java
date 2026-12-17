package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284977 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 6.
 * @author Gregory Morse
 */
public class A284977 extends Chomp {

  /** Construct the sequence. */
  public A284977() {
    super(Statistic.SELF, 6);
  }
}
