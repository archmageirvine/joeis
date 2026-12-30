package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.a057.A057890;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A272670 Numbers whose binary expansion is not palindromic but which when reversed and leading zeros omitted, does form a palindrome.
 * @author Gregory Morse
 */
public class A272670 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A272670() {
    super(1, new A057890().skip(1), Z::multiply2);
  }
}
