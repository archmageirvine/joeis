package irvine.oeis.a374;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A374800 Inverse permutation to A374799.
 * @author Gregory Morse
 */
public class A374800 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A374800() {
    super(0, new A374799());
  }
}
