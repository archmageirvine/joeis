package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337864 a(n) is the number formed by removing from n each digit if it is a duplicate of the previous digit, from left to right.
 * @author Gregory Morse
 */
public class A337864 extends LambdaSequence {

  /** Construct the sequence. */
  public A337864() {
    super(0, n -> new Z(Long.toString(n).replaceAll("(.)\\1+", "$1")));
  }
}
