package irvine.oeis.a380;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A380827 Least integer k such that the multiplicative group modulo n is a subgroup of the symmetric group S_k.
 * @author Gregory Morse
 */
public class A380827 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A380827() {
    super(new A000027(), n -> {
      Z sum = Z.ZERO;
      for (final Z k : UnitGroup.elementaryDivisors(n)) {
        sum = sum.add(k);
      }
      return sum.max(Z.ONE);
    });
  }
}
