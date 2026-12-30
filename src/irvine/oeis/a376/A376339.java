package irvine.oeis.a376;

import java.util.stream.LongStream;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376339 Number of nonnegative k &lt;= n such that 2^(n - k) + 3^k is prime.
 * @author Gregory Morse
 */
public class A376339 extends LambdaSequence {

  /** Construct the sequence. */
  public A376339() {
    super(0, n -> Z.valueOf(LongStream.rangeClosed(0, n).filter(k -> Z.ONE.shiftLeft(n - k).add(Z.THREE.pow(k)).isProbablePrime()).count()));
  }
}
