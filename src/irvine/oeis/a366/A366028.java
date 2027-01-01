package irvine.oeis.a366;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A366028 Inverse permutation to A366027.
 * @author Gregory Morse
 */
public class A366028 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A366028() {
    super(1, new A366027());
  }
}
