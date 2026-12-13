package irvine.oeis.a162;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A162502 Inverse permutation to A162501.
 * @author Gregory Morse
 */
public class A162502 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A162502() {
    super(1, new A162501());
  }
}
