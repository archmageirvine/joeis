package irvine.oeis.a252;

import irvine.oeis.a249.A249990;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A252448 Inverse permutation to A249990.
 * @author Gregory Morse
 */
public class A252448 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A252448() {
    super(1, new A249990());
  }
}
