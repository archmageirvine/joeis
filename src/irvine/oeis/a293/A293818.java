package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A293818 Number of integer-sided polygons having perimeter n, modulo rotations and reflections.
 * @author Gregory Morse
 */
public class A293818 extends LambdaSequence {

  /** Construct the sequence. */
  public A293818() {
    super(3, A293818::compute);
  }

  private static Z compute(final long n) {
    final Z sum = DivisorAggregate.sum(Z.valueOf(n), d -> Functions.PHI.z(n / d.longValueExact()).shiftLeft(d.longValueExact()));
    final Z correction = n % 4 < 2 ? Z.THREE.shiftLeft((n - 4) / 4) : Z.ONE.shiftLeft((n + 2) / 4);
    return DivisorAggregate.integer(new Q(sum, Z.valueOf(2 * n))).add(Z.ONE.shiftLeft((n - 3) / 2)).subtract(correction);
  }
}
