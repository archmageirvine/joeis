package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002034;

/**
 * A354861 Base-n digit sum of A002034(n)!.
 * @author Gregory Morse
 */
public class A354861 extends LambdaSequence {

  /** Construct the sequence. */
  public A354861() {
    super(2, n -> Functions.DIGIT_SUM.z(n, Functions.FACTORIAL.z(new A002034().a(n))));
  }
}
