package irvine.oeis.a360;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A360983 Inverse permutation to A360982.
 * @author Gregory Morse
 */
public class A360983 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A360983() {
    super(0, new A360982());
  }
}
