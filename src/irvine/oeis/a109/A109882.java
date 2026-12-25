package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A109882 Palindromes with either no internal digits or all internal digits are 0.
 * @author Gregory Morse
 */
public class A109882 extends LambdaSequence {

  /** Construct the sequence. */
  public A109882() {
    super(1,
      n -> n <= 10 ? Z.valueOf(n - 1) : Z.TEN.pow((n - 11) / 9 + 1).add(1).multiply((n - 11) % 9 + 1));
  }
}
