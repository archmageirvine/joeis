package irvine.oeis.a383;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A383845 Triangle T(n,k) read by rows: where T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where the elimination pattern is eliminate-eliminate-skip.
 * @author Gregory Morse
 */
public class A383845 extends JosephusTriangle {

  /** Construct the sequence. */
  public A383845() {
    super(k -> k == 1 ? 1 : 1 + k % 2);
  }
}
