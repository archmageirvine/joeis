package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.a215.A215023;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331084 The number of terms in the negaFibonacci representation of -n (A215023).
 * @author Gregory Morse
 */
public class A331084 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331084() {
    super(1, new A215023().skip(1), k -> Functions.DIGIT_SUM.z(k));
  }
}
