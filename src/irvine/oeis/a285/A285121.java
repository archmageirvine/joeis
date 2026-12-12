package irvine.oeis.a285;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000292;
import irvine.oeis.a056.A056737;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A285121 Min(|d(k+1-i) - d(i)|, for i = 1..k), where d(1),..,d(k) are the divisors of n*(n+1)*(n+2)/6.
 * @author Gregory Morse
 */
public class A285121 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A285121() {
    super(1, DirectSequence.create(new A056737()), new A000292());
  }
}
