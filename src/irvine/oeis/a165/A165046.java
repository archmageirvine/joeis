package irvine.oeis.a165;

import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165046 Number of n-digit numbers in a cycle (including fixed points) under the base-5 Kaprekar map A165032.
 * @author Gregory Morse
 */
public class A165046 extends LambdaSequence {

  /** Construct the sequence. */
  public A165046() {
    super(1, n -> Z.valueOf(KaprekarMap.cycles(5, n.intValue()).stream().mapToInt(List::size).sum()));
  }
}
