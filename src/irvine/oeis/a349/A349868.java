package irvine.oeis.a349;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A349868 Nobly abundant numbers (A349758) that are not abundant numbers (A005101).
 * @author Gregory Morse
 */
public class A349868 extends FilterSequence {

  /** Construct the sequence. */
  public A349868() {
    super(1, new A349758(), n -> !Predicates.ABUNDANT.is(n));
  }
}
