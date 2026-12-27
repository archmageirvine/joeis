package irvine.oeis.a096;

import irvine.oeis.InverseSequence;
import irvine.oeis.a095.A095773;

/**
 * A096182 Index of first occurrence of n in A095773.
 * @author Gregory Morse
 */
public class A096182 extends InverseSequence {

  /** Construct the sequence. */
  public A096182() {
    super(1, 1, new A095773());
  }
}
