package irvine.oeis.a381;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A381049 Triangle T(n,k) read by rows: where T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where one person is skipped and two people are eliminated.
 * @author Gregory Morse
 */
public class A381049 extends JosephusTriangle {

  /** Construct the sequence. */
  public A381049() {
    super(k -> 2 - (k + 1) % 2);
  }
}
