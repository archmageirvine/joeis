package irvine.oeis.a284;

import irvine.oeis.games.Chomp;

/**
 * A284969 a(n) is the number of self-conjugate partitions of n which represent Chomp positions with Sprague-Grundy value 2.
 * @author Gregory Morse
 */
public class A284969 extends Chomp {

  /** Construct the sequence. */
  public A284969() {
    super(Statistic.SELF, 2);
  }
}
