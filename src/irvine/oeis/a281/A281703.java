package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A281703 Numbers k such that A000005(k) = A000005(A000326(k)).
 * @author Gregory Morse
 */
public class A281703 extends FilterSequence {

  /** Construct the sequence. */
  public A281703() {
    super(1, new A000027(), n -> Functions.SIGMA0.z(n).equals(Functions.SIGMA0.z(n.multiply(n.multiply(3).subtract(1)).divide2())));
  }
}
