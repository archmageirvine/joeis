package irvine.oeis.a356;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A356231 Heinz number of the sequence (A356226) of lengths of maximal gapless submultisets of the prime indices of n.
 * @author Gregory Morse
 */
public class A356231 extends HeinzWords {

  /** Construct the sequence. */
  public A356231() {
    super(p -> Arrays.stream(A356226.lengths(p)).mapToObj(k -> Functions.PRIME.z(k)).reduce(Z.ONE, Z::multiply));
  }
}
