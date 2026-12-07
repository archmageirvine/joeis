package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046099;
import irvine.oeis.a056.A056170;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382420 The number of non-unitary prime divisors of the noncubefree numbers.
 * @author Gregory Morse
 */
public class A382420 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382420() {
    super(1, DirectSequence.create(new A056170()), new A046099());
  }
}
