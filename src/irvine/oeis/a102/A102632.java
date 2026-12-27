package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A102632 Smallest k such that at least one of 2^k+/-prime(n) is prime.
 * @author Gregory Morse
 */
public class A102632 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A102632() {
    super(1, new A000040(), p -> {
      Z t = Z.ONE;
      while (!t.add(p).isProbablePrime() && (t.compareTo(p) <= 0 || !t.subtract(p).isProbablePrime())) {
        t = t.multiply2();
      }
      return Z.valueOf(t.bitLength() - 1);
    });
  }
}
