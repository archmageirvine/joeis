package irvine.oeis.a165;

import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165085 Number of n-digit numbers in a cycle (including fixed points) under the base-7 Kaprekar map A165071.
 * @author Gregory Morse
 */
public class A165085 extends LambdaSequence {

  /** Construct the sequence. */
  public A165085() {
    super(1,
      n -> Z.valueOf(KaprekarMap.cycles(7, n.intValue()).stream().mapToLong(List::size).sum()));
  }
}
