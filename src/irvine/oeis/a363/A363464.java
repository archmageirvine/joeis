package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a052.A052294;

/**
 * A363464 Numbers k in A052294 with arithmetic derivative k' (A003415) in A052294.
 * @author Gregory Morse
 */
public class A363464 extends FilterSequence {

  /** Construct the sequence. */
  public A363464() {
    super(1, new A052294(), k -> Predicates.PRIME.is(Functions.ARD.z(k).bitCount()));
  }
}
