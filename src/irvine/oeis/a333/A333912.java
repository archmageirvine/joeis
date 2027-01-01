package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A333912 Numbers k such that phi(k) is not the sum of 3 squares, where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A333912 extends FilterSequence {

  /** Construct the sequence. */
  public A333912() {
    super(1, new A000027(), n -> {
      final Z phi = Functions.PHI.z(n);
      return phi.shiftRight(phi.getLowestSetBit() & -2).mod(8) == 7;
    });
  }
}
