package irvine.oeis.a217;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A217698 Primes of the form ((2^p -1)*(3^p -2))-2, where p is prime.
 * @author Georg Fischer
 */
public class A217698 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A217698() {
    super(new SimpleTransformSequence(new A000040(), p -> Z.TWO.pow(p).subtract(1).multiply(Z.THREE.pow(p).subtract(2)).subtract(2)));
  }
}
