package irvine.oeis.a165;

import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165007 Number of n-digit numbers in a cycle (including fixed points) under the base-3 Kaprekar map A164993.
 * @author Gregory Morse
 */
public class A165007 extends LambdaSequence {

  /** Construct the sequence. */
  public A165007() {
    super(1, n -> Z.valueOf(KaprekarMap.cycles(3, n.intValue()).stream().mapToInt(List::size).sum()));
  }
}
