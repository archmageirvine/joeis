package irvine.oeis.a263;

import irvine.oeis.Combiner;
import irvine.oeis.a262.A262507;

/**
 * A263280 a(n) = A262507(n) - A263279(n); number of integers k &gt; A259934(n) for which A155043(k) = n = A155043(A259934(n)).
 * @author Gregory Morse
 */
public class A263280 extends Combiner {

  /** Construct the sequence. */
  public A263280() {
    super(0, new A262507(), new A263279(), SUBTRACT);
  }
}
