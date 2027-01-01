package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A225563 Numbers whose totient-trajectory can be partitioned into two sets with the same sum.
 * @author Gregory Morse
 */
public class A225563 extends FilterSequence {

  /** Construct the sequence. */
  public A225563() {
    super(1, new A005408(), n -> {
      Z sums = Z.ONE;
      Z k = n;
      while (!k.isOne()) {
        sums = sums.or(sums.shiftLeft(k.intValueExact()));
        k = Functions.PHI.z(k);
      }
      final int total = sums.bitLength();
      return (total & 1) == 0 && sums.testBit(total / 2);
    });
  }
}
