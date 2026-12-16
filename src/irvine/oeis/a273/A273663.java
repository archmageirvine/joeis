package irvine.oeis.a273;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.PartialSumSequence;

/**
 * A273663 Least monotonic left inverse for A273670: a(1) = 0; for n &gt; 1, a(n) = A257680(A225901(n)) + a(n-1).
 * @author Gregory Morse
 */
public class A273663 extends PartialSumSequence {

  /** Construct the sequence. */
  public A273663() {
    super(1, new CharacteristicFunction(1, new A273670().skip(1)));
  }
}
