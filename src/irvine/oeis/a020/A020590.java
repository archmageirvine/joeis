package irvine.oeis.a020;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeDivisorClosure;

/**
 * A020590 Primes reachable from every vertex in the orbit of the least prime not dividing 5 under the map k -&gt; prime divisors of 4*k+5.
 * @author Georg Fischer
 */
public class A020590 extends PrimeDivisorClosure {

  /** Construct the sequence. */
  public A020590() {
    super(4, 5, Z.TWO);
  }
}
