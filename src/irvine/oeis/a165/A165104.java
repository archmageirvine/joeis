package irvine.oeis.a165;

import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165104 Number of n-digit numbers in a cycle (including fixed points) under the base-8 Kaprekar map A165090.
 * @author Gregory Morse
 */
public class A165104 extends LambdaSequence {

  /** Construct the sequence. */
  public A165104() {
    super(1,
      n -> Z.valueOf(KaprekarMap.cycles(8, n.intValue()).stream().mapToLong(List::size).sum()));
  }
}
