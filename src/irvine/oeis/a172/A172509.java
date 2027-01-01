package irvine.oeis.a172;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A172509 Numbers n such that Omega(n) = Omega(n - (digital sum of n)).
 * @author Gregory Morse
 */
public class A172509 extends FilterSequence {

  /** Construct the sequence. */
  public A172509() {
    super(1, new A000027(), n -> n.isOne() || (n.compareTo(Z.TEN) >= 0 && Functions.BIG_OMEGA.i(n) == Functions.BIG_OMEGA.i(n.subtract(Functions.DIGIT_SUM.z(n)))));
  }
}
