package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.a206.A206913;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A303534 Amount by which n exceeds the largest binary palindrome less than or equal to n.
 * @author Gregory Morse
 */
public class A303534 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A303534() {
    super(0, new A206913(), (n, v) -> Z.valueOf(n).subtract(v));
  }
}
