package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.base.ProlongableMorphismSequence;

/**
 * A270788 Unique fixed point of the 3-symbol Fibonacci morphism phi-hat_2.
 * @author Gregory Morse
 */
public class A270788 extends ProlongableMorphismSequence {

  /** Construct the sequence. */
  public A270788() {
    super(1, Z.ONE, digitImages(1, "12", "3", "12"));
  }
}
