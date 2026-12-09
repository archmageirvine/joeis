package irvine.oeis.a285;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000217;
import irvine.oeis.a056.A056737;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A285120 Min(|d(k+1-i) - d(i)|, for i = 1..k), where d(1),..,d(k) are the divisors of n(n+1)/2.
 * @author Gregory Morse
 */
public class A285120 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A285120() {
    super(1, DirectSequence.create(new A056737()), new A000217());
  }
}
