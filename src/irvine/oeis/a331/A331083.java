package irvine.oeis.a331;

import irvine.math.function.Functions;
import irvine.oeis.a215.A215022;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331083 The number of terms in the negaFibonacci representation of n (A215022).
 * @author Gregory Morse
 */
public class A331083 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A331083() {
    super(1, new A215022().skip(1), k -> Functions.DIGIT_SUM.z(k));
  }
}
