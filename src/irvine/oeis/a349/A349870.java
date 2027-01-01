package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A349870 Numbers k such that k and k+1 are both nobly abundant numbers (A349758).
 * @author Gregory Morse
 */
public class A349870 extends FilterSequence {

  /** Construct the sequence. */
  public A349870() {
    super(1, new A349758(), n -> Predicates.ABUNDANT.is(Functions.SIGMA0.z(n.add(1))) && Predicates.ABUNDANT.is(Functions.SIGMA1.z(n.add(1))));
  }
}
