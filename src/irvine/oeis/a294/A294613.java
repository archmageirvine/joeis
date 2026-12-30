package irvine.oeis.a294;

import irvine.math.cr.CR;
import irvine.oeis.a094.A094090;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A294613 Decimal expansion of the ratio of the peak wavelength of Hawking radiation to the Schwarzschild radius of a black hole.
 * @author Gregory Morse
 */
public class A294613 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A294613() {
    super(2, CR.PI.square().multiply(8).divide(new A094090().getCR()));
  }
}
