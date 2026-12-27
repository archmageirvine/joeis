package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A181952 n!, digits ordered, zeros omitted.
 * @author Gregory Morse
 */
public class A181952 extends LambdaSequence {

  /** Construct the sequence. */
  public A181952() {
    super(0, n -> Functions.DIGIT_SORT_ASCENDING.z(10, Functions.FACTORIAL.z(n)));
  }
}
