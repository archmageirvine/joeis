package irvine.oeis.a110;

import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A110137 Diagonal sums of A110135 when read as a number triangle.
 * @author Gregory Morse
 */
public class A110137 extends LambdaSequence {

  /** Construct the sequence. */
  public A110137() {
    this(new A110135());
  }

  private A110137(final A110135 table) {
    super(0, n -> Integers.SINGLETON.sum(0, n.intValue() / 2, k -> table.a(n - k, k)));
  }
}
