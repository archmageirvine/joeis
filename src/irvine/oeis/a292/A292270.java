package irvine.oeis.a292;

import irvine.math.OddResidueOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292270 Sum of all partial fractions in the algorithm used for calculation of A002326(n).
 * @author Gregory Morse
 */
public class A292270 extends LambdaSequence {

  /** Construct the sequence. */
  public A292270() {
    super(n -> {
      final OddResidueOrbit orbit = new OddResidueOrbit(n);
      // The sum of any subset of the n odd residues is at most n^2.
      if (n <= 3037000499L) {
        long sum = 0;
        do {
          orbit.advance();
          sum += orbit.value();
        } while (orbit.value() != 1);
        return Z.valueOf(sum);
      }
      Z sum = Z.ZERO;
      do {
        orbit.advance();
        sum = sum.add(orbit.value());
      } while (orbit.value() != 1);
      return sum;
    });
  }
}
