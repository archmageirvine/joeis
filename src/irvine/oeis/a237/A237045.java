package irvine.oeis.a237;

import irvine.oeis.Combiner;
import irvine.oeis.a015.A015128;
import irvine.oeis.a236.A236002;

/**
 * A237045 Number of overcompositions of n minus the number of overpartitions of n.
 * @author Gregory Morse
 */
public class A237045 extends Combiner {

  /** Construct the sequence. */
  public A237045() {
    super(0, new A236002(), new A015128(), SUBTRACT);
  }
}
