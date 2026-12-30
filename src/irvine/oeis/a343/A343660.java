package irvine.oeis.a343;

import irvine.oeis.Combiner;
import irvine.oeis.a005.A005361;

/**
 * A343660 Number of maximal pairwise coprime sets of at least two divisors &gt; 1 of n.
 * @author Gregory Morse
 */
public class A343660 extends Combiner {

  /** Construct the sequence. */
  public A343660() {
    super(1, new A343652(), new A005361(), SUBTRACT);
  }
}
