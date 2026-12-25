package irvine.oeis.a096;

import irvine.oeis.a002.A002275;
import irvine.oeis.transform.MultiTransformSequence;

/**
 * A096869 Difference between the n-th repunit and the next prime.
 * @author Gregory Morse
 */
public class A096869 extends MultiTransformSequence {
  /** Construct the sequence. */
  public A096869() {
    super(1, MultiTransformSequence.SUB, "", new A096497(), new A002275());
  }
}
