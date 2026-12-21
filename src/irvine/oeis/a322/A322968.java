package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.partition.RadixPartitions;

/**
 * A322968 Number of integer partitions of n with no ones whose parts are all powers of the same squarefree number.
 * @author Gregory Morse
 */
public class A322968 extends LambdaSequence {

  // For a fixed base b, divide all parts by b and count radix partitions of n/b.
  static Z count(final long n, final boolean squareFree) {
    Z count = squareFree ? Z.ZERO : Z.ONE;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne() && (squareFree ? Jaguar.factor(d).isSquareFree() : d.isPower() == null)) {
        count = count.add(RadixPartitions.count(Z.valueOf(n).divide(d), d.intValueExact()));
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A322968() {
    super(0, n -> n == 0 ? Z.ONE : count(n, true));
  }
}
