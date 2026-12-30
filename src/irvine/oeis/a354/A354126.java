package irvine.oeis.a354;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A354126 Inverse permutation to A354125.
 * @author Gregory Morse
 */
public class A354126 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A354126() {
    super(0, new A354125());
  }
}
