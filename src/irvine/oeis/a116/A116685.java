package irvine.oeis.a116;

import irvine.oeis.triangle.SmallerPartTriangle;

/**
 * A116685 Triangle read by rows: T(n,k) is number of partitions of n that have k parts smaller than the largest part (n&gt;=1, k&gt;=0).
 * @author Gregory Morse
 */
public class A116685 extends SmallerPartTriangle {

  /** Construct the sequence. */
  public A116685() {
    super(false);
  }
}
