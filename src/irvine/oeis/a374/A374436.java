package irvine.oeis.a374;

import irvine.math.z.Z;

/**
 * A374436 Triangle read by rows: T(n, k) = Product_{p in PF(n) union PF(k)} p, where PF(a) is the set of the prime factors of a.
 * @author Gregory Morse
 */
public class A374436 extends A374434 {

  /** Construct the sequence. */
  public A374436() {
    super(Z::lcm);
  }
}
