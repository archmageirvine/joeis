package irvine.oeis.a116;

import irvine.oeis.triangle.SmallerPartTriangle;

/**
 * A116687 Triangle read by rows: T(n,k) is the number of partitions of n for which the sum of the parts that are smaller than the largest part is equal to k (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A116687 extends SmallerPartTriangle {

  /** Construct the sequence. */
  public A116687() {
    super(true);
  }
}
