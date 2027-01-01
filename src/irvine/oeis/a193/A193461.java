package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A193461 Numbers k such that phi(k) divides 2*(k-1).
 * @author Gregory Morse
 */
public class A193461 extends FilterSequence {

  /** Construct the sequence. */
  public A193461() {
    super(1, new A000027(), n -> n.subtract(1).multiply2().mod(Functions.PHI.z(n)).isZero());
  }
}
