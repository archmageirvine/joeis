package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020576 Primes reachable from every vertex in the orbit of the least prime not dividing 3 under the map k -&gt; prime divisors of 2*k+3.
 * @author Georg Fischer
 */
public class A020576 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020576() {
    super(2, 3, Z.TWO);
  }
}
