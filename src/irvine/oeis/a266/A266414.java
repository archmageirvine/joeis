package irvine.oeis.a266;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A266414 Inverse permutation to A266413.
 * @author Gregory Morse
 */
public class A266414 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A266414() {
    super(1, new A266413());
  }
}
