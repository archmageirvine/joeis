package irvine.oeis.a165;

import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165026 Number of n-digit numbers in a cycle (including fixed points) under the base-4 Kaprekar map A165012.
 * @author Gregory Morse
 */
public class A165026 extends LambdaSequence {

  /** Construct the sequence. */
  public A165026() {
    super(1, n -> Z.valueOf(KaprekarMap.cycles(4, n.intValue()).stream().mapToInt(List::size).sum()));
  }
}
