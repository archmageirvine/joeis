package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a225.A225902;

/**
 * A359331 Nonprime numbers k for which k*k' is a palindrome, where k' is the arithmetic derivative of k (A003415).
 * @author Gregory Morse
 */
public class A359331 extends A225902 {

  @Override
  protected boolean accept(final long n, final Z d) {
    return !d.isOne() && Predicates.PALINDROME.is(d.multiply(n));
  }
}
