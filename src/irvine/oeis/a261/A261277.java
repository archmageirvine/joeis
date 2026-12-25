package irvine.oeis.a261;

import irvine.oeis.transform.RootSequence;

/**
 * A261277 Expansion of q^(-1/2) * (eta(q^3)^8 + 4 * eta(q^6)^8)^(1/2) in powers of q.
 * @author Gregory Morse
 */
public class A261277 extends RootSequence {

  /** Construct the sequence. */
  public A261277() {
    super(0, new A261278().skip(), 1, 2);
  }
}
