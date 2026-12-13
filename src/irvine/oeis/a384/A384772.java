package irvine.oeis.a384;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A384772 Triangle read by row: T(n,k) is the number of the k-th eliminated person in a variant of the Josephus problem in which first three people are skipped, then one is eliminated, repeating until all n people are eliminated.
 * @author Gregory Morse
 */
public class A384772 extends JosephusTriangle {

  /** Construct the sequence. */
  public A384772() {
    super(k -> 4);
  }
}
