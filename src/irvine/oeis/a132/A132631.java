package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A132631 Numbers k such that sigma(k+1)-k-1 divides sigma(k)-k, where sigma(k) is sum of positive divisors of n.
 * @author Gregory Morse
 */
public class A132631 extends FilterSequence {

  /** Construct the sequence. */
  public A132631() {
    super(1, new A000027().skip(1), k -> Functions.ALIQUOT.z(k).mod(Functions.ALIQUOT.z(k.add(1))).isZero());
  }
}
