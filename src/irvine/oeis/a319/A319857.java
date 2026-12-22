package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.a034.A034386;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319857 Difference between 4^n and the product of primes less than or equal to n.
 * @author Gregory Morse
 */
public class A319857 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319857() {
    super(0, new A034386(), (n, v) -> Z.FOUR.pow(n).subtract(v));
  }
}
