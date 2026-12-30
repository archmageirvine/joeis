package irvine.oeis.a295;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A295088 Inverse to A295087.
 * @author Gregory Morse
 */
public class A295088 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A295088() {
    super(0, new A295087());
  }
}
