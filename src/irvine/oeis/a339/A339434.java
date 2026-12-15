package irvine.oeis.a339;

import irvine.math.predicate.Predicates;
import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000040;

/**
 * A339434
 * @author Gregory Morse
 */
public class A339434 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A339434() {
    super(new A000040(), Predicates.PRIME::is);
  }
}
