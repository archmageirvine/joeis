package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A116008 n + sigma(n) + phi(n) is a cube.
 * @author Gregory Morse
 */
public class A116008 extends FilterSequence {

  /** Construct the sequence. */
  public A116008() {
    super(1, new A000027(), n -> Predicates.CUBE.is(n.add(Functions.SIGMA1.z(n)).add(Functions.PHI.z(n))));
  }
}
