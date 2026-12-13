package irvine.oeis.a248;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A248043 Inverse permutation to A248024.
 * @author Gregory Morse
 */
public class A248043 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A248043() {
    super(1, new A248024());
  }
}
