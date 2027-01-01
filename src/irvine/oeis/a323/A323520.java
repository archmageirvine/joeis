package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000961;

/**
 * A323520 Numbers of the form p^(k^2) where p is prime and k &gt;= 0.
 * @author Gregory Morse
 */
public class A323520 extends FilterSequence {

  /** Construct the sequence. */
  public A323520() {
    super(1, new A000961(), k -> Functions.BIG_OMEGA.z(k).isSquare());
  }
}
