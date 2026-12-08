package irvine.oeis.a165;

import java.util.List;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A165065 Number of n-digit numbers in a cycle (including fixed points) under the base-6 Kaprekar map A165051.
 * @author Gregory Morse
 */
public class A165065 extends LambdaSequence {

  /** Construct the sequence. */
  public A165065() {
    super(1,
      n -> Z.valueOf(KaprekarMap.cycles(6, n.intValue()).stream().mapToLong(List::size).sum()));
  }
}
