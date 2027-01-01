package irvine.oeis.a099;

import irvine.math.ArithmeticDerivativeOrbit;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A099308 Numbers m whose k-th arithmetic derivative is zero for some k. Complement of A099309.
 * @author Gregory Morse
 */
public class A099308 extends FilterSequence {

  /** Construct the sequence. */
  public A099308() {
    super(1, new A001477(), n -> new ArithmeticDerivativeOrbit(n).reachesZero());
  }
}
