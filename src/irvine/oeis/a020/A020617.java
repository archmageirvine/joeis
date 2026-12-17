package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020617 Primes reachable from every vertex in the orbit of the least prime not dividing 3 under the map k -&gt; prime divisors of 8*k+3.
 * @author Sean A. Irvine
 */
public class A020617 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020617() {
    super(8, 3, Z.TWO);
  }
}
