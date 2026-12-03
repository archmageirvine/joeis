package irvine.oeis.a119;

import java.util.List;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A119995 Fixed point of the morphism a -&gt; {a, a + 1, Ceiling(Log(a + 1))}, beginning with 0.
 * @author Gregory Morse
 */
public class A119995 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A119995() {
    super(0, Z.ZERO, v -> List.of(v, v.add(1), ceilingLog(v.add(1))));
  }

  private static Z ceilingLog(final Z n) {
    if (Z.ONE.equals(n)) {
      return Z.ZERO;
    }
    // e^k is not an integer for positive k, so exact comparisons terminate.
    final CR target = CR.valueOf(n);
    long k = 1;
    while (CR.valueOf(k).exp().compareTo(target) < 0) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
