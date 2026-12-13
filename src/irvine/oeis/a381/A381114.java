package irvine.oeis.a381;

import irvine.oeis.SpellingJosephus;
import irvine.oeis.triangle.JosephusTriangle;

/**
 * A381114 Triangle read by rows: T(n,k) is the number of the k-th eliminated person in a variation of the Josephus elimination process for n people, where the number of people skipped is equal to the number of letters in the previous number's English name.
 * @author Gregory Morse
 */
public class A381114 extends JosephusTriangle {

  /** Construct the sequence. */
  public A381114() {
    super(new SpellingJosephus(true));
  }
}
