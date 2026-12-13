package irvine.oeis.a321;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A321298 Triangle read by rows: T(n,k) is the number of the k-th eliminated person in the Josephus elimination process for n people and a count of 2, 1 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A321298 extends JosephusTriangle {

  /** Construct the sequence. */
  public A321298() {
    super(k -> 2);
  }
}
