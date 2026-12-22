package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217319 Numbers with binary representation ending in 4*k+2 or 4*k+3 zeros.
 * @author Gregory Morse
 */
public class A217319 extends FilterSequence {

  /** Construct the sequence. */
  public A217319() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.VALUATION.z(n, Z.valueOf(4)).isOdd());
  }
}
