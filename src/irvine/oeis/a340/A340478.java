package irvine.oeis.a340;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A340478 Inverse permutation to A340402.
 * @author Gregory Morse
 */
public class A340478 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A340478() {
    super(0, new A340402());
  }
}
