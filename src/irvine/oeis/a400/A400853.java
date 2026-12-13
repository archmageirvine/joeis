package irvine.oeis.a400;

import java.util.TreeSet;

import irvine.math.group.ReducedTotientRange;
import irvine.math.z.Z;
import irvine.oeis.a396.A396684;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400853 Largest number k such that the multiplicative group of squares modulo k is cyclic of order A396684(n), or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A400853 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400853() {
    super(new A396684(), n -> {
      final TreeSet<Z> preimages = ReducedTotientRange.squareCountPreimages(n, true);
      return preimages.isEmpty() ? Z.ZERO : preimages.last();
    });
  }
}
