package irvine.oeis.a103;

import irvine.oeis.InverseSequence;

/**
 * A103867 Inverse permutation to sequence A103865.
 * @author Gregory Morse
 */
public class A103867 extends InverseSequence {

  /** Construct the sequence. */
  public A103867() {
    super(1, 1, new A103865());
  }
}
