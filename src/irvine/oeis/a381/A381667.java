package irvine.oeis.a381;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A381667 Triangle read by row: T(n,k) is the number of the k-th eliminated person in the variation of the Josephus elimination process for n people where two people are skipped each step.
 * @author Gregory Morse
 */
public class A381667 extends JosephusTriangle {

  /** Construct the sequence. */
  public A381667() {
    super(k -> 3);
  }
}
