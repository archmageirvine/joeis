package irvine.oeis.a347;

import irvine.math.z.Z;

/**
 * A347181 Lexicographically earliest sequence of distinct positive integers such that the first digit of a(n) is visible in a(n) + a(n+1).
 * @author Gregory Morse
 */
public class A347181 extends A347180 {

  /** Construct the sequence. */
  public A347181() {
    super(Z::add);
  }
}
