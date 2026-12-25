package irvine.oeis.a216;

import irvine.oeis.PrependSequence;
import irvine.oeis.a066.A066417;
import irvine.oeis.a066.A066481;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A216982 Anti-Chowla's function: sum of anti-divisors of n except the largest.
 * @author Gregory Morse
 */
public class A216982 extends PairTransformSequence {
  /** Construct the sequence. */
  public A216982() {
    // At 1 and 2 there are no anti-divisors to subtract.
    super(1, new A066417(), new PrependSequence(1, new A066481(), 0, 0), (n, u, v) -> u.subtract(v));
  }
}
