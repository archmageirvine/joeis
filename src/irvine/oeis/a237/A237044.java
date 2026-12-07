package irvine.oeis.a237;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;
import irvine.oeis.a236.A236002;

/**
 * A237044 Number of overcompositions of n minus the number of partitions of n.
 * @author Gregory Morse
 */
public class A237044 extends Combiner {

  /** Construct the sequence. */
  public A237044() {
    super(0, new A236002(), new A000041(), SUBTRACT);
  }
}
