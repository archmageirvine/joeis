package irvine.oeis.a330;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A330090 Inverse permutation to A330081.
 * @author Gregory Morse
 */
public class A330090 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A330090() {
    super(0, new A330081());
  }
}
