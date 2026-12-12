package irvine.oeis.a400;

import java.util.TreeSet;

import irvine.math.group.ReducedTotientRange;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400854 Largest k such that A046073(k) = n, or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A400854 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A400854() {
    super(new A000027(), n -> {
      final TreeSet<Z> preimages = ReducedTotientRange.squareCountPreimages(n, false);
      return preimages.isEmpty() ? Z.ZERO : preimages.last();
    });
  }
}
