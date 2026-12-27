package irvine.oeis.a217;

import irvine.oeis.InverseSequence;

/**
 * A217013 Permutation of natural numbers arising from applying the walk of a square spiral (e.g. A214526) to the data of triangular horizontal-first spiral (defined in A214250).
 * @author Gregory Morse
 */
public class A217013 extends InverseSequence {

  /** Construct the sequence. */
  public A217013() {
    super(1, new A217294());
  }
}
