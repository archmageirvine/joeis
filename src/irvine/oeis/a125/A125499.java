package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A125499 Deficient even numbers.
 * @author Gregory Morse
 */
public class A125499 extends FilterSequence {

  /** Construct the sequence. */
  public A125499() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(2)), n -> Functions.SIGMA.z(1, n).compareTo(n.multiply(2)) < 0);
  }
}
