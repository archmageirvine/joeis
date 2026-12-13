package irvine.oeis.a354;

import irvine.oeis.Sequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a005.A005383;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354345 Numbers k such that k = x * A005383(i), where x is either 2, 3, 8, 9 or 15 and i &gt; 2 [i.e., A005383(i) &gt; 5].
 * @author Gregory Morse
 */
public class A354345 extends UnionSequence {

  private static Sequence multiples(final int m) {
    return new SimpleTransformSequence(1, new A005383().skip(2), n -> n.multiply(m));
  }

  /** Construct the sequence. */
  public A354345() {
    super(1, multiples(2), multiples(3), multiples(8), multiples(9), multiples(15));
  }
}
