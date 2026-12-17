package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284976 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 5.
 * @author Gregory Morse
 */
public class A284976 extends Chomp {

  /** Construct the sequence. */
  public A284976() {
    super(Statistic.SELF, 5);
  }
}
