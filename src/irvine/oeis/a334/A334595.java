package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334595 Binary interpretation of the right diagonal of the XOR-triangle with first row generated from the binary expansion of n.
 * @author Gregory Morse
 */
public class A334595 extends LambdaSequence {

  private static Z diagonal(final long n) {
    final XorTriangle triangle = new XorTriangle(Z.valueOf(n));
    Z res = Z.ZERO;
    while (triangle.hasNext()) {
      res = res.multiply2();
      if (triangle.next().isOdd()) {
        res = res.add(1);
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A334595() {
    super(1, A334595::diagonal);
  }
}
