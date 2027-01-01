package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.a002.A002808;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A218344 Smallest k such that k*(n-th composite)+1 is prime.
 * @author Gregory Morse
 */
public class A218344 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A218344() {
    super(1, new A002808(), c -> {
      Z k = Z.ONE;
      while (!c.multiply(k).add(1).isProbablePrime()) {
        k = k.add(1);
      }
      return k;
    });
  }
}
