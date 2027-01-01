package irvine.oeis.a118;

import irvine.oeis.InverseSequence;

/**
 * A118318 Inverse permutation to sequence A118317.
 * @author Gregory Morse
 */
public class A118318 extends InverseSequence {

  /** Construct the sequence. */
  public A118318() {
    super(1, 1, new A118317());
  }
}
