package irvine.oeis.a274;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A274210 Decimal expansion of the reciprocal of the constant in A274195.
 * @author Gregory Morse
 */
public class A274210 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A274210() {
    super(0, A274192.radius(3));
  }
}
