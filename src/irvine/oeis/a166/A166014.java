package irvine.oeis.a166;

import irvine.oeis.a138.A138607;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A166014 Inverse permutation to A138607.
 * @author Gregory Morse
 */
public class A166014 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A166014() {
    super(1, new A138607());
  }
}
