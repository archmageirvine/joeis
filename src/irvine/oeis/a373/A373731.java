package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A373731 Semiprimes k such that the digit reversal of k is a semiprime &gt; k.
 * @author Gregory Morse
 */
public class A373731 extends FilterSequence {

  /** Construct the sequence. */
  public A373731() {
    super(1, new A001358(), n -> {
      final Z r = Functions.REVERSE.z(n);
      return r.compareTo(n) > 0 && Predicates.SEMIPRIME.is(r);
    });
  }
}
