package irvine.oeis.a356;

import irvine.math.PrimorialCoprimeRounding;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A356314 Positions of primorial numbers (A002110) in A356309.
 * @author Gregory Morse
 */
public class A356314 extends FilterSequence {

  /** Construct the sequence. */
  public A356314() {
    super(1, new A000027(), n -> Predicates.PRIMORIAL.is(PrimorialCoprimeRounding.round(n, true)));
  }
}
