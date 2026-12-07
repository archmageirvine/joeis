package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a056.A056170;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382968 The number of non-unitary prime divisors of the n-th biquadratefree number that is not squarefree.
 * @author Gregory Morse
 */
public class A382968 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382968() {
    super(1, DirectSequence.create(new A056170()), new A382967());
  }
}
