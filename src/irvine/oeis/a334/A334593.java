package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334593 Number of ones in XOR-triangle with first row generated from the binary expansion of n.
 * @author Gregory Morse
 */
public class A334593 extends LambdaSequence {

  static Z ones(final long n) {
    final XorTriangle triangle = new XorTriangle(Z.valueOf(n));
    long count = 0;
    while (triangle.hasNext()) {
      count += triangle.next().bitCount();
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A334593() {
    super(1, A334593::ones);
  }
}
