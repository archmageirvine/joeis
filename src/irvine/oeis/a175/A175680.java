package irvine.oeis.a175;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a001.A001358;

/**
 * A175680 Semiprimes that are not Chen semiprimes A175634.
 * @author Gregory Morse
 */
public class A175680 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A175680() {
    super(1, new A001358(), new A175634());
  }
}
