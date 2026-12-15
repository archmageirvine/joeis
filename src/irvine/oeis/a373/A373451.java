package irvine.oeis.a373;

import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A373451 Number T(n,k) of (binary) heaps of length n whose element set equals [k]; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A373451 extends LambdaTriangle {

  /** Construct the sequence. */
  public A373451() {
    super(0, new BinaryHeapLabels()::onto);
  }
}
