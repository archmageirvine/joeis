package irvine.oeis.a287;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005153;

/**
 * A287682 Triples of practical numbers: numbers n such that n-2, n, n+2 are all practical numbers.
 * @author Gregory Morse
 */
public class A287682 extends FilterSequence {

  /** Construct the sequence. */
  public A287682() {
    super(1, new A005153(), k -> k.compareTo(Z.TWO) > 0
      && Predicates.PRACTICAL.is(k.subtract(2))
      && Predicates.PRACTICAL.is(k.add(2)));
  }
}
