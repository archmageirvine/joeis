package irvine.oeis.a217;

import irvine.oeis.InverseSequence;

/**
 * A217010 Permutation of natural numbers arising from applying the walk of a square spiral (e.g., A214526) to the data of right triangular type-1 spiral (defined in A214230).
 * @author Gregory Morse
 */
public class A217010 extends InverseSequence {

  /** Construct the sequence. */
  public A217010() {
    super(1, new A217291());
  }
}
