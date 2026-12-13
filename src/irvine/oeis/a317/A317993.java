package irvine.oeis.a317;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.UnitGroup;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317993 Number of k such that (Z/kZ)* is isomorphic to (Z/nZ)*, where (Z/nZ)* is the multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public class A317993 extends LambdaSequence {

  static Z groupMultiplicity(final Z n) {
    final List<Z> factors = UnitGroup.invariantFactors(n);
    long count = 0;
    for (final Z k : InverseEuler.inversePhi(Functions.PHI.z(n))) {
      if (UnitGroup.invariantFactors(k).equals(factors)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A317993() {
    super(1, n -> groupMultiplicity(Z.valueOf(n)));
  }
}
