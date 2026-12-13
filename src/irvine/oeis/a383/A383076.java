package irvine.oeis.a383;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A383076 Triangle T(n,k) read by rows: where T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where the elimination pattern is eliminate-skip-eliminate.
 * @author Gregory Morse
 */
public class A383076 extends JosephusTriangle {

  /** Construct the sequence. */
  public A383076() {
    super(k -> 1 + (k + 1) % 2);
  }
}
