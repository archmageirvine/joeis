package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210524 a(n) = n - sum of even digits of n.
 * @author Gregory Morse
 */
public class A210524 extends LambdaSequence {

  /** Construct the sequence. */
  public A210524() {
    super(0, n -> Z.valueOf(n - n.toString().chars().filter(c -> (c & 1) == 0).map(c -> c - '0').sum()));
  }
}
