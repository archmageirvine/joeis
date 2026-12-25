package irvine.oeis.a239;

import irvine.oeis.Combiner;
import irvine.oeis.a116.A116682;
import irvine.oeis.a116.A116684;

/**
 * A239292 (sum of all odd parts of all strict partitions of n) - (sum of all even parts of all strict partitions of n); for "strict", see Comments.
 * @author Gregory Morse
 */
public class A239292 extends Combiner {

  /** Construct the sequence. */
  public A239292() {
    super(0, new A116682(), new A116684(), (u, v) -> u.subtract(v));
  }
}
