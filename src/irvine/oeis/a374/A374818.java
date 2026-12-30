package irvine.oeis.a374;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A374818 Inverse permutation to A374817.
 * @author Gregory Morse
 */
public class A374818 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A374818() {
    super(1, new A374817());
  }
}
