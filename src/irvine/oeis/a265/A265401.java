package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A265401 Numbers m for which gcd{k=1..m-1} binomial(2*m, 2*k) = 1.
 * @author Gregory Morse
 */
public class A265401 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A265401() {
    super(1, 1, new A265388(), Z::isOne);
  }
}
