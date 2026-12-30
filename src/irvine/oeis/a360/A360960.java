package irvine.oeis.a360;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A360960 Inverse permutation to A360959.
 * @author Gregory Morse
 */
public class A360960 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A360960() {
    super(0, new A360959());
  }
}
