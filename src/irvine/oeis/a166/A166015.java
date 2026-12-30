package irvine.oeis.a166;

import irvine.oeis.a138.A138608;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A166015 Inverse permutation to A138608.
 * @author Gregory Morse
 */
public class A166015 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A166015() {
    super(1, new A138608());
  }
}
