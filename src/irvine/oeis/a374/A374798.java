package irvine.oeis.a374;

import irvine.oeis.InverseSequence;

/**
 * A374798 Inverse permutation to A374797.
 * @author Gregory Morse
 */
public class A374798 extends InverseSequence {

  /** Construct the sequence. */
  public A374798() {
    super(1, 1, new A374797());
  }
}
