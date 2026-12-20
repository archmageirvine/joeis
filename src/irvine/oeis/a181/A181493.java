package irvine.oeis.a181;

import irvine.math.z.Z;

/**
 * A181493 Numbers of the form 3*2^k which are the average of twin primes, i.e., a(n)-1 and a(n)+1 are both prime.
 * @author Georg Fischer
 */
public class A181493 extends A181491 {

  @Override
  public Z next() {
    return super.next().add(1);
  }
}
