package irvine.oeis.a128;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128975 a(n) = the number of unordered triples of integers (a,b,c) with a+b+c=n, whose bitwise XOR is zero. Equivalently, the number of three-heap nim games with n stones which are in a losing position for the first player.
 * @author Gregory Morse
 */
public class A128975 extends LambdaSequence {

  /** Construct the sequence. */
  public A128975() {
    super(1, n -> (n & 1) == 1 ? Z.ZERO : Z.THREE.pow(Long.bitCount(n) - 1).subtract(1).divide2());
  }
}
