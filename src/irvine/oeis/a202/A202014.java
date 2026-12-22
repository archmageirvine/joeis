package irvine.oeis.a202;

import irvine.oeis.InverseSequence;
import irvine.oeis.a063.A063882;

/**
 * A202014 Smallest m such that A063882(m) = n.
 * @author Gregory Morse
 */
public class A202014 extends InverseSequence {

  /** Construct the sequence. */
  public A202014() {
    super(1, 1, new A063882(), 1);
  }
}
