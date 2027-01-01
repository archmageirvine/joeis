package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A354711 Numbers k such that the number of divisors of k divides k-1.
 * @author Gregory Morse
 */
public class A354711 extends FilterSequence {

  /** Construct the sequence. */
  public A354711() {
    super(1, new A000027(), k -> k.subtract(1).mod(Functions.SIGMA0.z(k)).isZero());
  }
}
