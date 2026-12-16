package irvine.oeis.a273;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.PartialSumSequence;
import irvine.oeis.a256.A256450;

/**
 * A273662 Least monotonic left inverse for A256450: a(1) = 0; for n &gt; 1, a(n) = A257680(n) + a(n-1).
 * @author Gregory Morse
 */
public class A273662 extends PartialSumSequence {

  /** Construct the sequence. */
  public A273662() {
    super(1, new CharacteristicFunction(1, new A256450().skip(1)));
  }
}
