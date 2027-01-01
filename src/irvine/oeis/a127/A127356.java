package irvine.oeis.a127;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A127356 a(n) is the smallest k &gt; 0 such that k^2 + prime(n) is prime.
 * @author Gregory Morse
 */
public class A127356 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A127356() {
    super(1, new A000040(), p -> {
      Z k = Z.ONE;
      while (!p.add(k.square()).isProbablePrime()) {
        k = k.add(1);
      }
      return k;
    });
  }
}
