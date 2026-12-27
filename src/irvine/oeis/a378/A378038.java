package irvine.oeis.a378;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a112.A112925;

/**
 * A378038 First differences of A112925 = greatest squarefree number &lt; prime(n).
 * @author Gregory Morse
 */
public class A378038 extends DifferenceSequence {

  /** Construct the sequence. */
  public A378038() {
    super(1, new A112925());
  }
}
