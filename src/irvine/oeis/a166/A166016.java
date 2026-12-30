package irvine.oeis.a166;

import irvine.oeis.a138.A138609;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A166016 Inverse permutation to A138609.
 * @author Gregory Morse
 */
public class A166016 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A166016() {
    super(1, new A138609());
  }
}
