package irvine.oeis.a159;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000217;
import irvine.oeis.a139.A139250;

/**
 * A159790 Toothpick number A139250(n) minus triangular number A000217(n).
 * @author Gregory Morse
 */
public class A159790 extends Combiner {

  /** Construct the sequence. */
  public A159790() {
    super(new A139250(), new A000217(), SUBTRACT);
  }
}
