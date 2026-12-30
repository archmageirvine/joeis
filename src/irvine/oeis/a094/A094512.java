package irvine.oeis.a094;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A094512 Inverse of A094511.
 * @author Gregory Morse
 */
public class A094512 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A094512() {
    super(1, new A094511());
  }
}
