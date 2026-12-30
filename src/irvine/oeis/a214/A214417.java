package irvine.oeis.a214;

import irvine.oeis.a105.A105027;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A214417 Inverse permutation to A105027.
 * @author Gregory Morse
 */
public class A214417 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A214417() {
    super(0, new A105027());
  }
}
