package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000032;

/**
 * A337172 Numbers k such that L(k+2)^L(k) mod L(k+1) is a Lucas number, where L = A000032.
 * @author Georg Fischer
 */
public class A337172 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A337172() {
    super(1, 1, new A000032().skip(1), (k, t) -> Predicates.LUCAS.is(Functions.LUCAS.z(k + 2).modPow(t, Functions.LUCAS.z(k + 1))));
  }
}
