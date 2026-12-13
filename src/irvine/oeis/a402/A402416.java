package irvine.oeis.a402;

import java.util.List;

import irvine.math.group.UnitSquareCosets;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A402416 a(n) is the largest minimal element of cosets of (Z/nZ)*^2 in (Z/nZ)*, where (Z/nZ)* is the multiplicative group of integers modulo n and (Z/nZ)*^2 is the subgroup of squares.
 * @author Gregory Morse
 */
public class A402416 extends SimpleTransformSequence {

  protected A402416(final Sequence moduli) {
    super(moduli, n -> {
      final List<Z> representatives = UnitSquareCosets.representatives(n);
      return representatives.get(representatives.size() - 1);
    });
  }

  /** Construct the sequence. */
  public A402416() {
    this(new A000027());
  }
}
