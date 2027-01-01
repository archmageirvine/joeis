package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A354715 Numbers k such that the number of divisors of k divides k-2.
 * @author Gregory Morse
 */
public class A354715 extends FilterSequence {

  /** Construct the sequence. */
  public A354715() {
    super(1, new A000027(), k -> k.subtract(2).mod(Functions.SIGMA0.z(k)).isZero());
  }
}
