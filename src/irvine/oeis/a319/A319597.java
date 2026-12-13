package irvine.oeis.a319;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A319597 Number of conjugacy classes for a non-abelian group of order p^3, where p is prime: a(n) = p^2 + p - 1 where p = prime(n).
 * @author Gregory Morse
 */
public class A319597 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A319597() {
    super(new A000040(), p -> p.square().add(p).subtract(1));
  }
}
