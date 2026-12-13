package irvine.oeis.a378;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A378682 Triangle T(n,k) read by rows: where T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where the first person is eliminated, and after that, every second person is eliminated.
 * @author Gregory Morse
 */
public class A378682 extends JosephusTriangle {

  /** Construct the sequence. */
  public A378682() {
    super(k -> k == 1 ? 1 : 2);
  }
}
