package irvine.oeis.a129;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A129675 Inverse permutation to A129674.
 * @author Gregory Morse
 */
public class A129675 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A129675() {
    super(1, new A129674());
  }
}
