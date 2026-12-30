package irvine.oeis.a249;

import irvine.oeis.a203.A203069;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A249918 Inverse permutation to A203069.
 * @author Gregory Morse
 */
public class A249918 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A249918() {
    super(1, new A203069());
  }
}
