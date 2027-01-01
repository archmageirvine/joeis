package irvine.oeis.a267;

import irvine.oeis.PrependSequence;
import irvine.oeis.transform.InversePermutationSequence;

/**
 * A267320 Smallest m such that A267238(m) = n.
 * @author Gregory Morse
 */
public class A267320 extends InversePermutationSequence {

  /** Construct the sequence. */
  public A267320() {
    super(0, new PrependSequence(0, new A267238(), 0));
  }
}
