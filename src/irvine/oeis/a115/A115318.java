package irvine.oeis.a115;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A115318 Inverse of A115316.
 * @author Gregory Morse
 */
public class A115318 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A115318() {
    super(1, new A115316());
  }
}
