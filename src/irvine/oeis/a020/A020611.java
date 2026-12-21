package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020611 Primes reachable from every vertex in the orbit of the least prime not dividing 6 under the map k -&gt; prime divisors of 7*k+6.
 * @author Sean A. Irvine
 */
public class A020611 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020611() {
    super(7, 6, Z.FIVE);
  }
}
