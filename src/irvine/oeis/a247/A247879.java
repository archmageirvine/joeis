package irvine.oeis.a247;

import irvine.oeis.a248.A248025;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A247879 Inverse permutation to A248025.
 * @author Gregory Morse
 */
public class A247879 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A247879() {
    super(1, new A248025());
  }
}
