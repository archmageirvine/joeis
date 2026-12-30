package irvine.oeis.a367;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A367291 Inverse permutation to A367290.
 * @author Gregory Morse
 */
public class A367291 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A367291() {
    super(1, new A367290());
  }
}
