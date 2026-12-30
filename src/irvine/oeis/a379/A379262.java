package irvine.oeis.a379;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A379262 Inverse permutation to A379261.
 * @author Gregory Morse
 */
public class A379262 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A379262() {
    super(0, new A379261());
  }
}
