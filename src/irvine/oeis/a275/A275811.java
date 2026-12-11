package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a225.A225901;
import irvine.oeis.a264.A264990;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275811 Number of nonzero digits on a maximally occupied slope of factorial base representation of n: a(n) = A051903(A275734(n)). See comments for the definition.
 * @author Gregory Morse
 */
public class A275811 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275811() {
    super(0, DirectSequence.create(new A264990()), new A225901());
  }
}
