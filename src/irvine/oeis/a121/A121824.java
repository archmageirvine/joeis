package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.a074.A074606;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A121824 Primes of the form (3^n + 5^n)/2.
 * @author Georg Fischer
 */
public class A121824 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A121824() {
    super(new SimpleTransformSequence(new A074606(), Z::divide2));
  }
}
