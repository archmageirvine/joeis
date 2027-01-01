package irvine.oeis.a256;

import irvine.oeis.a238.A238258;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A256254 Decimal expansion of a constant related to A258399, A258426 and A258499.
 * @author Gregory Morse
 */
public class A256254 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A256254() {
    super(2, new A238258().getCR().multiply(32));
  }
}
