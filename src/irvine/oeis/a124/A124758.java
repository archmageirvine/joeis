package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.CompositionPartSequence;

/**
 * A124758 Product of the parts of the compositions in standard order.
 * @author Gregory Morse
 */
public class A124758 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124758() {
    super(0, 0, Functions.PRODUCT::z);
  }
}
