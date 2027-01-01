package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A339690 Positive integers of the form 4^i*9^j*k with gcd(k,6)=1.
 * @author Gregory Morse
 */
public class A339690 extends FilterSequence {

  /** Construct the sequence. */
  public A339690() {
    super(1, new A000027(), n -> (n.getLowestSetBit() & 1) == 0 && (Functions.VALUATION.l(n, Z.THREE) & 1) == 0);
  }
}
