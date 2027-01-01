package irvine.oeis.a237;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A237611 Squarefree numbers of form 16*k^4 + 40*k^3 + 33*k^2 + 12*k + 2, k&gt;0.
 * @author Gregory Morse
 */
public class A237611 extends FilterSequence {

  /** Construct the sequence. */
  public A237611() {
    super(1, new LambdaSequence(1, k -> Z.valueOf(k).multiply(16).add(40).multiply(k).add(33).multiply(k).add(12).multiply(k).add(2)), Predicates.SQUARE_FREE::is);
  }
}
