package irvine.oeis.a326;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326032 a(2^x + ... + 2^z) = w(x) + ... + w(z), where x...z are distinct nonnegative integers and w = A000120.
 * @author Gregory Morse
 */
public class A326032 extends LambdaSequence {

  /** Construct the sequence. */
  public A326032() {
    super(0, n -> Z.valueOf(IntStream.range(0, Long.SIZE).filter(k -> (n & (1L << k)) != 0).map(Integer::bitCount).sum()));
  }
}
