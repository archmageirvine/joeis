package irvine.oeis.a210;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A210771 Inverse permutation to A210770.
 * @author Gregory Morse
 */
public class A210771 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A210771() {
    super(1, new A210770());
  }
}
