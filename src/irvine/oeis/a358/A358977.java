package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A358977 Numbers that are coprime to the sum of their primorial base digits (A276150).
 * @author Gregory Morse
 */
public class A358977 extends FilterSequence {

  /** Construct the sequence. */
  public A358977() {
    super(1, new A000027(), n -> Functions.GCD.z(n, Z.valueOf(PrimorialDigits.sum(n))).isOne());
  }
}
