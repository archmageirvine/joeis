package irvine.oeis.a270;

import irvine.math.group.ReducedTotientInverse;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A270562 a(n) is the largest number m satisfying lambda(m)=n, or zero if there is no solution, where lambda(m) is Carmichael's lambda function A002322(m).
 * @author Gregory Morse
 */
public class A270562 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A270562() {
    super(new A000027(), ReducedTotientInverse::largest);
  }
}
