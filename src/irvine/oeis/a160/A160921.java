package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A160921 Numbers k such that k / (A000005(k)*(A000005(k)+1)/2) is an integer.
 * @author Gregory Morse
 */
public class A160921 extends FilterSequence {

  /** Construct the sequence. */
  public A160921() {
    super(1, new A000027(), n -> n.mod(Functions.TRIANGULAR.z(Functions.SIGMA0.z(n))).isZero());
  }
}
