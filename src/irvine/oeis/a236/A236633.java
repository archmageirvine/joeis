package irvine.oeis.a236;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A236633 Number of overcompositions of n minus the number of compositions of n.
 * @author Gregory Morse
 */
public class A236633 extends Combiner {

  /** Construct the sequence. */
  public A236633() {
    super(0, new A236002(), new A011782(), SUBTRACT);
  }
}
