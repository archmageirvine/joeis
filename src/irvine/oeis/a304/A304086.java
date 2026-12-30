package irvine.oeis.a304;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A304086 Inverse of A304085.
 * @author Gregory Morse
 */
public class A304086 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A304086() {
    super(1, new A304085());
  }
}
