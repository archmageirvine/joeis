package irvine.oeis.a287;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005153;

/**
 * A287681 Twin practical numbers: numbers k such that both k and k+2 are practical numbers.
 * @author Gregory Morse
 */
public class A287681 extends FilterSequence {

  /** Construct the sequence. */
  public A287681() {
    super(1, new A005153(), k -> Predicates.PRACTICAL.is(k.add(2)));
  }
}
