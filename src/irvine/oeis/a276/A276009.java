package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A276009 Decrement each nonzero digit by one in factorial base representation of n: a(n) = n - A276008(n).
 * @author Gregory Morse
 */
public class A276009 extends LambdaSequence {

  /** Construct the sequence. */
  public A276009() {
    super(0, n -> Z.valueOf(n).subtract(ONES.a(n)));
  }
  private static final A276008 ONES = new A276008();
}
