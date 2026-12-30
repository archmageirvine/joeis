package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.a272.A272670;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A273245 Non-palindromic binary numbers whose reversal is a palindrome.
 * @author Gregory Morse
 */
public class A273245 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A273245() {
    super(1, new A272670(), t -> new Z(t.toString(2)));
  }
}
