package irvine.oeis.a374;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A374792 Inverse permutation to A374791.
 * @author Gregory Morse
 */
public class A374792 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A374792() {
    super(0, new A374791());
  }
}
