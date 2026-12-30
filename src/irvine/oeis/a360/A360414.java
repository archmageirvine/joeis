package irvine.oeis.a360;

import irvine.oeis.transform.InversePermutationSequence;

/**
 * A360414 Inverse permutation to A360413.
 * @author Gregory Morse
 */
public class A360414 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A360414() {
    super(0, new A360413());
  }
}
