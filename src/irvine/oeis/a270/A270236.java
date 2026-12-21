package irvine.oeis.a270;

import irvine.oeis.transform.OrderedBlockSizes;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A270236 Triangle T(n,p) read by rows: the number of occurrences of p in the restricted growth functions of length n.
 * @author Gregory Morse
 */
public class A270236 extends LambdaTriangle {

  /** Construct the sequence. */
  public A270236() {
    super(1, 1, 1, new OrderedBlockSizes()::get);
  }
}
