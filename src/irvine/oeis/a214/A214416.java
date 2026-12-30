package irvine.oeis.a214;

import irvine.oeis.a105.A105025;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A214416 Inverse permutation to A105025.
 * @author Gregory Morse
 */
public class A214416 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A214416() {
    super(0, new A105025());
  }
}
