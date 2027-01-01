package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A225940 Numbers n such that prime(n) divides prime(2*n) + prime(3*n).
 * @author Gregory Morse
 */
public class A225940 extends FilterSequence {

  /** Construct the sequence. */
  public A225940() {
    super(1, new A000027(), k -> Functions.PRIME.z(k.multiply2()).add(Functions.PRIME.z(k.multiply(3))).mod(Functions.PRIME.z(k)).isZero());
  }
}
