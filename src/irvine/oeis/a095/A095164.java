package irvine.oeis.a095;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A095164 Index of the first occurrence of n in A095163.
 * @author Gregory Morse
 */
public class A095164 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A095164() {
    super(1, new A095163());
  }
}
