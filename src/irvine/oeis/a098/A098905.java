package irvine.oeis.a098;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A098905 Odd numbers whose number of distinct prime factors is positive and even.
 * @author Gregory Morse
 */
public class A098905 extends FilterSequence {

  /** Construct the sequence. */
  public A098905() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(3)), n -> Functions.OMEGA.z(n).isEven());
  }
}
