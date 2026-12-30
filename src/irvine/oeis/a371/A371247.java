package irvine.oeis.a371;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A371247 Inverse permutation to A371246.
 * @author Gregory Morse
 */
public class A371247 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A371247() {
    super(1, new A371246());
  }
}
