package irvine.oeis.a099;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A099309 Numbers n whose k-th arithmetic derivative is nonzero for all k. Complement of A099308.
 * @author Gregory Morse
 */
public class A099309 extends FilterSequence {

  /** Construct the sequence. */
  public A099309() {
    super(1, new A001477(), n -> !new ArithmeticDerivativeOrbit(n).reachesZero());
  }
}
