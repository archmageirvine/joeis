package irvine.oeis.a166;

import irvine.oeis.a138.A138606;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A166013 Inverse permutation to A138606.
 * @author Gregory Morse
 */
public class A166013 extends InversePermutationSequence {
  /** Construct the sequence. */
  public A166013() {
    super(1, new A138606());
  }
}
