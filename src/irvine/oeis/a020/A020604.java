package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020604 Primes reachable from every vertex in the orbit of the least prime not dividing 7 under the map k -&gt; prime divisors of 6*k+7.
 * @author Georg Fischer
 */
public class A020604 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020604() {
    super(6, 7, Z.TWO);
  }
}
