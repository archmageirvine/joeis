package irvine.oeis.a381;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A381623 Triangle read by rows: T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where the first person is eliminated, then two people are skipped, and then the process repeats.
 * @author Gregory Morse
 */
public class A381623 extends JosephusTriangle {

  /** Construct the sequence. */
  public A381623() {
    super(k -> k == 1 ? 1 : 3);
  }
}
