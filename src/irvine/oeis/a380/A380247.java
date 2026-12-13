package irvine.oeis.a380;

import irvine.oeis.SpellingJosephus;
import irvine.oeis.triangle.JosephusTriangle;

/**
 * A380247 Triangle read by rows: T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where the number of people skipped correspond to the number of letters in the next number in English alphabet.
 * @author Gregory Morse
 */
public class A380247 extends JosephusTriangle {

  /** Construct the sequence. */
  public A380247() {
    super(new SpellingJosephus(false));
  }
}
