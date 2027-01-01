package irvine.oeis.a258;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A258330 Inverse permutation to A258329.
 * @author Gregory Morse
 */
public class A258330 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A258330() {
    super(1, new A258329());
  }
}
