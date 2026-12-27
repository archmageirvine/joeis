package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A329147 Replace in n each nonzero digit d with prime(d).
 * @author Gregory Morse
 */
public class A329147 extends LambdaSequence {

  /** Construct the sequence. */
  public A329147() {
    super(0, n -> DigitEdits.mapDecimal(n, d -> d == 0 ? "0" : Functions.PRIME.z(d).toString()));
  }
}
