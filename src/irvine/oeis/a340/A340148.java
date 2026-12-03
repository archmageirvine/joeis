package irvine.oeis.a340;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.a063.A063994;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A340148 a(n) = Product_{distinct primes p dividing n} gcd(q-1, A003961(n)-1), where q = A151800(p), the next prime larger than p.
 * @author Gregory Morse
 */
public class A340148 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A340148() {
    super(1, DirectSequence.create(new A063994()), new A003961());
  }
}
