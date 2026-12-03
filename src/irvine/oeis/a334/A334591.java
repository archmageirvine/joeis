package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334591 Side length of largest triangle of zeros in the XOR-triangle with first row generated from the binary expansion of n.
 * @author Gregory Morse
 */
public class A334591 extends LambdaSequence {

  private static Z length(final long n) {
    final Z word = Z.valueOf(n);
    final XorTriangle triangle = new XorTriangle(word);
    int longest = 0;
    for (int width = word.bitLength(); triangle.hasNext(); --width) {
      final Z row = triangle.next();
      int run = 0;
      for (int k = 0; k < width; ++k) {
        run = row.testBit(k) ? 0 : run + 1;
        longest = Math.max(longest, run);
      }
    }
    return Z.valueOf(longest);
  }

  /** Construct the sequence. */
  public A334591() {
    super(1, A334591::length);
  }
}
