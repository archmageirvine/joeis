package irvine.oeis.a187;

import irvine.oeis.a093.A093506;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A187790 Inverse permutation to A093506.
 * @author Gregory Morse
 */
public class A187790 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A187790() {
    super(1, new A093506());
  }
}
