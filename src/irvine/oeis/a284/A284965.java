package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284965 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 1.
 * @author Gregory Morse
 */
public class A284965 extends Chomp {

  /** Construct the sequence. */
  public A284965() {
    super(Statistic.SELF, 1);
  }
}
