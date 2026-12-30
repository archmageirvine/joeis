package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A132630 Numbers n such that sigma(n)-n divides sigma(n+1)-n-1, where sigma(n) is sum of positive divisors of n.
 * @author Gregory Morse
 */
public class A132630 extends FilterSequence {

  /** Construct the sequence. */
  public A132630() {
    super(1, new A000027().skip(1), k -> Functions.ALIQUOT.z(k.add(1)).mod(Functions.ALIQUOT.z(k)).isZero());
  }
}
