package irvine.oeis.a098;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A098313 Inverse of A098311.
 * @author Gregory Morse
 */
public class A098313 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A098313() {
    super(1, new A098311());
  }
}
