package irvine.oeis.a386;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A386641 Triangle read by row: T(n,k) is the number of the k-th eliminated person in a variant of the Josephus problem in which one person is skipped, then one is eliminated, then two people are skipped, then the next person is eliminated and so on.
 * @author Gregory Morse
 */
public class A386641 extends JosephusTriangle {

  /** Construct the sequence. */
  public A386641() {
    super(k -> (long) k + 1);
  }
}
