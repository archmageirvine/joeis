package irvine.oeis.a285;

import irvine.oeis.DirectSequence;
import irvine.oeis.a008.A008864;
import irvine.oeis.a056.A056737;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A285124 Min(|d(k+1-i) - d(i)|, for i = 1..k), where d(1),..,d(k) are the divisors of prime(n) + 1.
 * @author Gregory Morse
 */
public class A285124 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A285124() {
    super(1, DirectSequence.create(new A056737()), new A008864());
  }
}
