package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a175.A175255;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362225 Primes of the form (2*p^2 + 1)/3 where p is a prime &gt; 3.
 * @author Gregory Morse
 */
public class A362225 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362225() {
    super(1, new A175255().skip(1), v -> Z.TWO.multiply(v).add(1).divide(3));
  }
}
