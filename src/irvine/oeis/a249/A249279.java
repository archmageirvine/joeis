package irvine.oeis.a249;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A249279 Inverse permutation of A249278 (such that first digit of a(n+1) has parity of a(n)).
 * @author Gregory Morse
 */
public class A249279 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A249279() {
    super(0, new A249278());
  }
}
