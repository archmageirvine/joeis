package irvine.oeis.a118;

import irvine.oeis.InverseSequence;

/**
 * A118316 Inverse permutation to sequence A118315.
 * @author Gregory Morse
 */
public class A118316 extends InverseSequence {

  /** Construct the sequence. */
  public A118316() {
    super(1, 1, new A118315());
  }
}
