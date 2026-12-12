package irvine.oeis.a129;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056539;
import irvine.oeis.a165.A165199;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A129594 Involution of nonnegative integers induced by the conjugation of the partition encoded in the run lengths of binary expansion of n.
 * @author Gregory Morse
 */
public class A129594 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A129594() {
    super(0, DirectSequence.create(new A056539()), new A165199());
  }
}
