package irvine.oeis.a249;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A249506 Inverse permutation to A249494 (= permutation of the positive integers such that the parity of the first digit of a(n+1) equals that of a(n)'s last digit).
 * @author Gregory Morse
 */
public class A249506 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A249506() {
    super(1, new A249494());
  }
}
