package irvine.oeis.a343;

import irvine.oeis.a065.A065043;
import irvine.oeis.cons.BinaryToDecimalExpansionSequence;

/**
 * A343784 Decimal expansion of Sum_{k&gt;=1} A065043(k)/2^k.
 * @author Gregory Morse
 */
public class A343784 extends BinaryToDecimalExpansionSequence {

  /** Construct the sequence. */
  public A343784() {
    super(0, new A065043());
  }
}
