package irvine.oeis.a342;

import irvine.oeis.DirectSequence;
import irvine.oeis.a007.A007953;
import irvine.oeis.a051.A051885;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A342829 a(n) is the smallest number whose sum of digits is equal to the sum of digits of n.
 * @author Gregory Morse
 */
public class A342829 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A342829() {
    super(1, DirectSequence.create(new A051885()), new A007953());
  }
}
