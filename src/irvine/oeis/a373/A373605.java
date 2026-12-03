package irvine.oeis.a373;

import irvine.oeis.DirectSequence;
import irvine.oeis.a195.A195017;
import irvine.oeis.a276.A276086;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A373605 Sum of the even-indexed digits minus the sum of the odd-indexed digits in the primorial base representation (A049345) of n.
 * @author Gregory Morse
 */
public class A373605 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A373605() {
    super(0, DirectSequence.create(new A195017()), new A276086());
  }
}
