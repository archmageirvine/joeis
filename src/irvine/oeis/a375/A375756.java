package irvine.oeis.a375;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A375756 Inverse permutation to A375755.
 * @author Gregory Morse
 */
public class A375756 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A375756() {
    super(1, new A375755());
  }
}
