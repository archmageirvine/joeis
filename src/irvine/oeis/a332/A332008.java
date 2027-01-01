package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A332008 Numbers k such that phi(k) and phi(k+1) are perfect powers (A001597).
 * @author Gregory Morse
 */
public class A332008 extends FilterSequence {

  /** Construct the sequence. */
  public A332008() {
    super(1, new A000027(), n -> n.isOne() || (Predicates.POWER.is(Functions.PHI.z(n)) && Predicates.POWER.is(Functions.PHI.z(n.add(1)))));
  }
}
