package irvine.oeis.a382;

import irvine.oeis.a053.A053669;
import irvine.oeis.a380.A380539;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A382248 Smallest number k that is neither squarefree nor a prime power such that k is coprime to n.
 * @author Gregory Morse
 */
public class A382248 extends PairTransformSequence {

  /** Construct the sequence. */
  public A382248() {
    super(1, new A053669(), new A380539(), (n, u, v) -> u.square().multiply(v));
  }
}
