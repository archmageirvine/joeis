package irvine.oeis.a129;

import irvine.oeis.a003.A003051;
import irvine.oeis.a131.A131743;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A129033 Number of n-node triangulations of the torus S_1 in which every node has degree &gt;= 6.
 * @author Gregory Morse
 */
public class A129033 extends PairTransformSequence {

  /** Construct the sequence. */
  public A129033() {
    super(6, new A003051().skip(5), new A131743().skip(5), (n, u, v) -> u.subtract(v).subtract(2));
  }
}
