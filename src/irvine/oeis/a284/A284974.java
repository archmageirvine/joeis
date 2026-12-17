package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284974 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 3.
 * @author Gregory Morse
 */
public class A284974 extends Chomp {

  /** Construct the sequence. */
  public A284974() {
    super(Statistic.SELF, 3);
  }
}
