package irvine.oeis.a382;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A382358 Triangle read by rows: T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people, where in each round, the first person is skipped, the second eliminated and the third is skipped.
 * @author Gregory Morse
 */
public class A382358 extends JosephusTriangle {

  /** Construct the sequence. */
  public A382358() {
    super(k -> k == 1 ? 2 : 3);
  }
}
