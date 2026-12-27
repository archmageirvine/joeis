package irvine.oeis.a194;

import irvine.oeis.a061.A061395;
import irvine.oeis.a334.A334437;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A194546 Triangle read by rows: T(n,k) is the largest part of the k-th partition of n, with partitions in colexicographic order.
 * @author Gregory Morse
 */
public class A194546 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A194546() {
    super(0, new A334437(), new A061395()::a);
  }
}
