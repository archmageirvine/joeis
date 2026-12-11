package irvine.oeis.a381;

import irvine.oeis.a053.A053669;
import irvine.oeis.a380.A380539;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A381805 Smallest composite squarefree number that is coprime to n.
 * @author Gregory Morse
 */
public class A381805 extends PairTransformSequence {

  /** Construct the sequence. */
  public A381805() {
    super(1, new A053669(), new A380539(), (n, u, v) -> u.multiply(v));
  }
}
