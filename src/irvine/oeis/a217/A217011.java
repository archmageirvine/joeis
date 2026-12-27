package irvine.oeis.a217;

import irvine.oeis.InverseSequence;

/**
 * A217011 Permutation of natural numbers arising from applying the walk of a square spiral (e.g. A214526) to the data of right triangular type-2 spiral (defined in A214251).
 * @author Gregory Morse
 */
public class A217011 extends InverseSequence {

  /** Construct the sequence. */
  public A217011() {
    super(1, new A217292());
  }
}
